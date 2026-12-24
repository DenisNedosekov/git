import com.lesfurets.jenkins.unit.BasePipelineTest
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import static org.assertj.core.api.Assertions.assertThat

class BaseTest extends BasePipelineTest{

    @BeforeEach
    @Override
    void setUp() throws Exception{
        scriptRoots += 'src/test/groovy/jenkins/jenkinsfiles'
        scriptExtension = ''
        super.setUp()
    }

    @Test
    void buildStatusFailure(){
        runScript ('fail.groovy')
        assertThat(binding.getVariable('currentBuild').result).isEqualTo('FAILURE')
        assertThat(binding.getVariable('currentBuild').currentResult).isEqualTo('SUCCESS')
    }

    @Test
    void buildStatusSuccess(){
        runScript ('success.groovy')
        assertThat(binding.getVariable('currentBuild').result).isEqualTo('SUCCESS')
        assertThat(binding.getVariable('currentBuild').currentResult).isEqualTo('SUCCESS')

    }

}
