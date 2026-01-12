import com.chotot.HomePage
import com.fw.lib.Pages

"1 click button xác nhận"
Pages.As(HomePage).clickButtonXacNhan("Xác nhận")

"2 Click thông tin cần search"
Pages.As(HomePage).clickCategory(search)

"3. expected url"
Pages.As(HomePage).verifyDirecPage(url)