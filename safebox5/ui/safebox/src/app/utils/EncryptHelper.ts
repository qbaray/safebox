export class EncryptHelper {

    public static encrypt(str: string): string {
        if(str == null || str.trim().length == 0) {
            return null;
        }
        let encPasss = "";
        let maxChars = 0;
        for (let i = 0; i < str.length; i++) {
            let hxcc = str.charCodeAt(i).toString(16);
            if(hxcc.length > maxChars) {
                maxChars = hxcc.length;
            } else {
                while(hxcc.length < maxChars) {
                    hxcc = "0" + hxcc;       
                }
            }
            encPasss += hxcc;
        }
        encPasss = maxChars.toString() + encPasss;
        return encPasss;
    }

    public static dencrypt(str: string): string {
        if(str == null || str.trim().length == 0) {
            return null;
        }
        let dencPasss = "";
        const maxchars: number = Number(str.charAt(0));        
        for (let i = 1; i < str.length; i+=maxchars) {
            const hx =  str.substring(i, i + maxchars);    
            const ic = Number("0x" + hx);             
            const s = String.fromCharCode(ic);
            dencPasss += s;
        }
        return dencPasss;
    }
}