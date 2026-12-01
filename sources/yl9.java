// default package

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ er9 b;

    public /* synthetic */ yl9(er9 er9Var, byte b) {
        this.a = b;
        this.b = er9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                break;
            default:
                er9 er9Var = this.b;
                er9Var.H = null;
                xk0 xk0Var = er9Var.y;
                if (xk0Var != null) {
                    TL_iv.PageBlock pageBlock = xk0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = er9Var.f.getText().toString();
                        if (!obj.equals(er9Var.I)) {
                            xk0 xk0Var2 = er9Var.y;
                            String str = ((TL_iv.pageBlockPreformatted) xk0Var2.b).language;
                            int i = er9Var.J + 1;
                            er9Var.J = i;
                            cq2 cq2Var = new cq2(er9Var, i, xk0Var2, obj, (byte) 6);
                            or8 or8Var = pl2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = or8.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                pl2.a.d(spannableString.toString(), b, new r82((Object) spannableString, (Object) cq2Var, (byte) 8));
                                break;
                            } else {
                                gl.d3(new kb2(cq2Var, spannableString, (byte) 19));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
