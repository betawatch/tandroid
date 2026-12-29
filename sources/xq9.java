// default package

import android.text.SpannableString;
import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class xq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw9 b;

    public /* synthetic */ xq9(bw9 bw9Var, byte b) {
        this.a = b;
        this.b = bw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w();
                break;
            default:
                bw9 bw9Var = this.b;
                bw9Var.K = null;
                nm0 nm0Var = bw9Var.y;
                if (nm0Var != null) {
                    TL_iv.PageBlock pageBlock = nm0Var.b;
                    if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                        String obj = bw9Var.f.getText().toString();
                        if (!obj.equals(bw9Var.L)) {
                            nm0 nm0Var2 = bw9Var.y;
                            String str = ((TL_iv.pageBlockPreformatted) nm0Var2.b).language;
                            int i = bw9Var.M + 1;
                            bw9Var.M = i;
                            wq2 wq2Var = new wq2(bw9Var, i, nm0Var2, obj, (byte) 6);
                            ex8 ex8Var = gm2.a;
                            SpannableString spannableString = new SpannableString(obj);
                            String b = ex8.b(str);
                            if (!b.isEmpty() && spannableString.length() != 0) {
                                gm2.a.e(spannableString.toString(), b, new f92((Object) spannableString, (Object) wq2Var, (byte) 8));
                                break;
                            } else {
                                nm.h3(new ac2(wq2Var, spannableString, (byte) 20));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
