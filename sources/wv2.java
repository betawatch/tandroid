// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wv2 implements ap7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wv2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        va vaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c30 c30Var = (c30) obj;
                if (i == 25) {
                    c30Var.o(false);
                    break;
                }
                break;
            case 1:
                gpb gpbVar = (gpb) obj;
                if (i == 263) {
                    gpbVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                ((fx0) obj).invalidate();
                break;
            case 3:
                n29 n29Var = (n29) obj;
                if (objArr.length > 1 && objArr[1] == n29Var.k2) {
                    n29Var.y0();
                    break;
                }
                break;
            case 4:
                smb smbVar = (smb) obj;
                if (i == 257) {
                    gl.d3(new ibb(smbVar, (byte) 14));
                    break;
                }
                break;
            case 5:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                hxc hxcVar = (hxc) obj;
                if (!hxcVar.r && (vaVar = hxcVar.a) != null) {
                    vaVar.g3.O(true);
                    break;
                }
                break;
        }
    }
}
