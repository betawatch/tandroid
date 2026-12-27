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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xa2 implements xfe {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ y71 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ bqd e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ KeyEvent.Callback j;

    public /* synthetic */ xa2(String str, String[] strArr, ImageView imageView, bqd bqdVar, boolean z, int[] iArr, y71 y71Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = bqdVar;
        this.d = z;
        this.i = iArr;
        this.c = y71Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        bqd bqdVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        y71 y71Var = this.c;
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
                        hrd.s(imageView, fqd.k7, bqdVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i = -iArr[0];
                            iArr[0] = i;
                            an.F3(i, imageView, null);
                        }
                    } else {
                        hrd.s(imageView, fqd.A6, bqdVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    y71Var.setEnabled(!bool.booleanValue());
                    horizontalScrollView.setVisibility(bitmap != null ? 0 : 8);
                    zArr[0] = bool.booleanValue();
                    break;
                }
                break;
            default:
                rg5 rg5Var = (rg5) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                gy7 gy7Var = (gy7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !rg5Var.m && !rg5Var.n) {
                    boolean z2 = rg5Var.p;
                    zArr2[0] = z2;
                    y71Var.setEnabled(z2);
                    if (!zArr2[0]) {
                        if (str == null) {
                            str = oo6.M0(2131742346, null);
                            ug5.m("preview", str);
                        }
                        w51.d0(str, gy7Var.H, bqdVar);
                        break;
                    } else if (!z) {
                        SpannableStringBuilder t = c.t(wallettransaction.fee, true);
                        CharSequence s = cVar.s(wallettransaction.fee, true);
                        textView.setText(TextUtils.isEmpty(s) ? oo6.V(null, null, 2131742562, t) : oo6.V(null, null, 2131742561, t, s));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ xa2(boolean[] zArr, rg5 rg5Var, boolean[] zArr2, y71 y71Var, boolean z, c cVar, TextView textView, gy7 gy7Var, bqd bqdVar) {
        this.b = zArr;
        this.f = rg5Var;
        this.g = zArr2;
        this.c = y71Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = gy7Var;
        this.e = bqdVar;
    }
}
