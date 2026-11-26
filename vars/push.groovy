def call(String repo, String imageName, String tag, String credentialID){
  echo 'Pushing to Docker Hub'
            
  withCredentials([
      usernamePassword(
          credentialsId: "${credentialID}",
          usernameVariable: 'DOCKER_USER',
          passwordVariable: 'DOCKER_PASS'
      )
  ]) {
      sh """
          set +x

          printf '%s' "$DOCKER_PASS" | docker login \
              -u "$DOCKER_USER" \
              --password-stdin

          docker image tag ${imageName}:${tag} ${repo}/${imageName}:${tag}

          docker push ${repo}/${imageName}:${tag}
      """
}
}
