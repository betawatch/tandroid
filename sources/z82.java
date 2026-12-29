// default package

import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class z82 implements nbf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ w61 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ule e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ KeyEvent.Callback j;

    public /* synthetic */ z82(String str, String[] strArr, ImageView imageView, ule uleVar, boolean z, int[] iArr, w61 w61Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = uleVar;
        this.d = z;
        this.i = iArr;
        this.c = w61Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ule uleVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        w61 w61Var = this.c;
        Object obj5 = this.g;
        Object obj6 = this.f;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                ImageView imageView = (ImageView) obj4;
                int[] iArr = (int[]) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) callback;
                Bitmap bitmap = (Bitmap) obj;
                Boolean bool = (Boolean) obj2;
                if (TextUtils.equals((String) obj6, ((String[]) obj5)[0])) {
                    if (bool.booleanValue()) {
                        ane.s(imageView, yle.k7, uleVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i = -iArr[0];
                            iArr[0] = i;
                            nm.F3(i, imageView, null);
                        }
                    } else {
                        ane.s(imageView, yle.A6, uleVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    w61Var.setEnabled(!bool.booleanValue());
                    horizontalScrollView.setVisibility(bitmap != null ? 0 : 8);
                    zArr[0] = bool.booleanValue();
                    break;
                }
                break;
            default:
                rc5 rc5Var = (rc5) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                ts7 ts7Var = (ts7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !rc5Var.m && !rc5Var.n) {
                    boolean z2 = rc5Var.p;
                    zArr2[0] = z2;
                    w61Var.setEnabled(z2);
                    if (!zArr2[0]) {
                        if (str == null) {
                            str = fj6.M0(2131742311, null);
                            uc5.m("preview", str);
                        }
                        v41.d0(str, ts7Var.H, uleVar);
                        break;
                    } else if (!z) {
                        SpannableStringBuilder t = c.t(wallettransaction.fee, true);
                        CharSequence s = cVar.s(wallettransaction.fee, true);
                        textView.setText(TextUtils.isEmpty(s) ? fj6.V(null, null, 2131742527, t) : fj6.V(null, null, 2131742526, t, s));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ z82(boolean[] zArr, rc5 rc5Var, boolean[] zArr2, w61 w61Var, boolean z, c cVar, TextView textView, ts7 ts7Var, ule uleVar) {
        this.b = zArr;
        this.f = rc5Var;
        this.g = zArr2;
        this.c = w61Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = ts7Var;
        this.e = uleVar;
    }
}
