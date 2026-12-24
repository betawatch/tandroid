// default package

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dx9 b;

    public /* synthetic */ zr9(dx9 dx9Var, byte b) {
        this.a = b;
        this.b = dx9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                break;
            default:
                dx9 dx9Var = this.b;
                dx9Var.H = null;
                vl0 vl0Var = dx9Var.y;
                if (vl0Var != null) {
                    TL_iv.PageBlock pageBlock = vl0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = dx9Var.f.getText().toString();
                        if (!obj.equals(dx9Var.I)) {
                            vl0 vl0Var2 = dx9Var.y;
                            String str = ((TL_iv.pageBlockPreformatted) vl0Var2.b).language;
                            int i = dx9Var.J + 1;
                            dx9Var.J = i;
                            ir2 ir2Var = new ir2(dx9Var, i, vl0Var2, obj, (byte) 6);
                            mx8 mx8Var = wm2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = mx8.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                wm2.a.e(spannableString.toString(), b, new g92((Object) spannableString, (Object) ir2Var, (byte) 8));
                                break;
                            } else {
                                bm.g3(new jc2(ir2Var, spannableString, (byte) 18));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
