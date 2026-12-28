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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class y82 implements w7f {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ v61 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ wie e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ KeyEvent.Callback j;

    public /* synthetic */ y82(String str, String[] strArr, ImageView imageView, wie wieVar, boolean z, int[] iArr, v61 v61Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = wieVar;
        this.d = z;
        this.i = iArr;
        this.c = v61Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        wie wieVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        v61 v61Var = this.c;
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
                        cke.s(imageView, aje.k7, wieVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i = -iArr[0];
                            iArr[0] = i;
                            nm.F3(i, imageView, null);
                        }
                    } else {
                        cke.s(imageView, aje.A6, wieVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    v61Var.setEnabled(!bool.booleanValue());
                    horizontalScrollView.setVisibility(bitmap != null ? 0 : 8);
                    zArr[0] = bool.booleanValue();
                    break;
                }
                break;
            default:
                pc5 pc5Var = (pc5) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                or7 or7Var = (or7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !pc5Var.m && !pc5Var.n) {
                    boolean z2 = pc5Var.p;
                    zArr2[0] = z2;
                    v61Var.setEnabled(z2);
                    if (!zArr2[0]) {
                        if (str == null) {
                            str = ki6.M0(2131742346, null);
                            sc5.m("preview", str);
                        }
                        u41.d0(str, or7Var.H, wieVar);
                        break;
                    } else if (!z) {
                        SpannableStringBuilder t = c.t(wallettransaction.fee, true);
                        CharSequence s = cVar.s(wallettransaction.fee, true);
                        textView.setText(TextUtils.isEmpty(s) ? ki6.V(null, null, 2131742562, t) : ki6.V(null, null, 2131742561, t, s));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ y82(boolean[] zArr, pc5 pc5Var, boolean[] zArr2, v61 v61Var, boolean z, c cVar, TextView textView, or7 or7Var, wie wieVar) {
        this.b = zArr;
        this.f = pc5Var;
        this.g = zArr2;
        this.c = v61Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = or7Var;
        this.e = wieVar;
    }
}
