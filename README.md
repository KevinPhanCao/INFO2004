# ELEC5619_Group52_Assignment2

## How to use github:

### 0.clone:
`git clone https://github.sydney.edu.au/jyon5793/ELEC5619_Group52_Assignment2.git`

### 0.set account
```
git config --global user.email "your Unikey@uni.sydney.edu.au"
git config --global user.name "your name"
```

### 1.pull (or use IDE)
Please make sure to pull update code before starting your work EVERYTIME.

`git pull`

### 2.push (or use IDE)
```
$ git add .
# Adds the file to your local repository and stages it for commit. 
#若要取消暂存文件，请使用“git reset HEAD YOUR-FILE”。
```
```
$ git commit -m "文件说明"
# Commits the tracked changes and prepares them to be pushed to a remote repository. 
#要删除此提交并修改文件，请使用 'git reset --soft HEAD~1' 并再次提交和添加文件。

```

```
$ git push
# Pushes the changes in your local repository up to the remote repository you specified as the origin
将本地存储库中的更改推送到 你的 GitHub Enterprise Server 实例。
```
