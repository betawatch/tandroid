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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ya2 implements jhe {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ z71 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ krd e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ KeyEvent.Callback j;

    public /* synthetic */ ya2(String str, String[] strArr, ImageView imageView, krd krdVar, boolean z, int[] iArr, z71 z71Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = krdVar;
        this.d = z;
        this.i = iArr;
        this.c = z71Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        krd krdVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        z71 z71Var = this.c;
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
                        qsd.s(imageView, ord.k7, krdVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i = -iArr[0];
                            iArr[0] = i;
                            an.F3(i, imageView, null);
                        }
                    } else {
                        qsd.s(imageView, ord.A6, krdVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    z71Var.setEnabled(!bool.booleanValue());
                    horizontalScrollView.setVisibility(bitmap != null ? 0 : 8);
                    zArr[0] = bool.booleanValue();
                    break;
                }
                break;
            default:
                tg5 tg5Var = (tg5) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                uy7 uy7Var = (uy7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !tg5Var.m && !tg5Var.n) {
                    boolean z2 = tg5Var.p;
                    zArr2[0] = z2;
                    z71Var.setEnabled(z2);
                    if (!zArr2[0]) {
                        if (str == null) {
                            str = qo6.M0(2131742346, null);
                            wg5.m("preview", str);
                        }
                        x51.d0(str, uy7Var.H, krdVar);
                        break;
                    } else if (!z) {
                        SpannableStringBuilder t = c.t(wallettransaction.fee, true);
                        CharSequence s = cVar.s(wallettransaction.fee, true);
                        textView.setText(TextUtils.isEmpty(s) ? qo6.V(null, null, 2131742562, t) : qo6.V(null, null, 2131742561, t, s));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ya2(boolean[] zArr, tg5 tg5Var, boolean[] zArr2, z71 z71Var, boolean z, c cVar, TextView textView, uy7 uy7Var, krd krdVar) {
        this.b = zArr;
        this.f = tg5Var;
        this.g = zArr2;
        this.c = z71Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = uy7Var;
        this.e = krdVar;
    }
}
