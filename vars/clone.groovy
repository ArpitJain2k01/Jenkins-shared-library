def call(String repoURL, String branch){
  echo 'Cloning the repository'
  git url: repoURL, branch: branch
  echo 'Clone complete'
}
