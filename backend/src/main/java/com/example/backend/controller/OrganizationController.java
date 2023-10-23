package com.example.backend.controller;

import java.io.IOException;
import java.util.Optional;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.backend.annotation.RawResponse;
import com.example.backend.constant.OrganizationStatus;
import com.example.backend.controller.model.OrganizationResponseVO;
import com.example.backend.controller.model.OrganizationSignupRequestVO;
import com.example.backend.entity.Organization;
import com.example.backend.exception.BackendException;
import com.example.backend.exception.ErrorEnum;
import com.example.backend.security.user.User;
import com.example.backend.service.OrganizationService;

import io.swagger.v3.oas.annotations.Parameter;

@RestController
@RequestMapping("/organization")
public class OrganizationController {
    @Autowired
    private OrganizationService organizationService;

    @PostMapping("/submit")
    public void submitOrganization(@Parameter(hidden = true) User user,
            @Valid @RequestBody OrganizationSignupRequestVO requestVO) {
        Organization organization = new Organization();
        BeanUtils.copyProperties(requestVO, organization);
        organizationService.signup(organization, user.getUser());
    }

    /**
     * @param user
     * @param file accecpt an official documentation of pdf format
     * @throws IOException
     */
    @PostMapping("/verifications")
    public void submitVerification(@Parameter(hidden = true) User user,
            @RequestParam("file") MultipartFile file) throws IOException {
        if (!file.getOriginalFilename().endsWith(".pdf")) {
            throw new BackendException(ErrorEnum.ERROR, "Please upload a pdf file");
        }
        Organization organization = user.getUser().getOrganization();
        if (organization == null) {
            throw new BackendException(ErrorEnum.ERROR, "You are not an institutional user");
        }
        organization.setDocumentation(file.getBytes());
        organizationService.save(organization);
    }

    @GetMapping("/verifications")
    public Page<OrganizationResponseVO> getAllVerifications(Pageable pageable) {
        Page<Organization> organizations = organizationService.findAll(pageable);
        return organizations.map(organization -> {
            OrganizationResponseVO responseVO = new OrganizationResponseVO();
            BeanUtils.copyProperties(organization, responseVO);
            return responseVO;
        });
    }

    @GetMapping("/organizations/{id}")
    public OrganizationResponseVO getOrganization(@PathVariable Long id) {
        OrganizationResponseVO responseVO = new OrganizationResponseVO();
        organizationService.findById(id).ifPresent(organization -> {
            BeanUtils.copyProperties(organization, responseVO);
        });
        return responseVO;
    }

    @RawResponse
    @GetMapping(value = "/download/{id}", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public @ResponseBody Resource downloadDocumentation(@Parameter(hidden = true) HttpServletResponse response,
            @PathVariable Long id) {
        Optional<Organization> optional = organizationService.findById(id);
        if (optional.isEmpty()) {
            return null;
        }
        response.setHeader("Content-disposition", "attachment; filename=documentation.pdf");
        return new ByteArrayResource(optional.get().getDocumentation());
    }

    @PostMapping("/review/{id}")
    public void reviewOrganization(@PathVariable Long id) {
        organizationService.findById(id).ifPresent(organization -> {
            organization.setStatus(OrganizationStatus.UNDER_REVIEW);
            organizationService.save(organization);
        });
    }

    @PostMapping("/approve/{id}")
    public void approveOrganization(@PathVariable Long id) {
        organizationService.findById(id).ifPresent(organization -> {
            organization.setStatus(OrganizationStatus.AUTHENTICATED);
            organizationService.save(organization);
        });
    }

    @PostMapping("/reject/{id}")
    public void rejectOrganization(@PathVariable Long id) {
        organizationService.findById(id).ifPresent(organization -> {
            organization.setStatus(OrganizationStatus.NOT_AUTHENTICATED);
            organizationService.save(organization);
        });
    }
}
