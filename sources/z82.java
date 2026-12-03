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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z82 implements jic {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ b61 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ stb e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ KeyEvent.Callback j;

    public /* synthetic */ z82(String str, String[] strArr, ImageView imageView, stb stbVar, boolean z, int[] iArr, b61 b61Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = stbVar;
        this.d = z;
        this.i = iArr;
        this.c = b61Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        stb stbVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        b61 b61Var = this.c;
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
                        uub.s(imageView, wtb.q7, stbVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i = -iArr[0];
                            iArr[0] = i;
                            pl.C3(i, imageView, null);
                        }
                    } else {
                        uub.s(imageView, wtb.G6, stbVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    b61Var.setEnabled(!bool.booleanValue());
                    horizontalScrollView.setVisibility(bitmap != null ? 0 : 8);
                    zArr[0] = bool.booleanValue();
                    break;
                }
                break;
            default:
                p85 p85Var = (p85) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                vo7 vo7Var = (vo7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !p85Var.m && !p85Var.n) {
                    boolean z2 = p85Var.p;
                    zArr2[0] = z2;
                    b61Var.setEnabled(z2);
                    if (!zArr2[0]) {
                        if (str == null) {
                            str = qf6.M0(2131742541, null);
                            t85.m("preview", str);
                        }
                        c41.d0(str, vo7Var.E, stbVar);
                        break;
                    } else if (!z) {
                        SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                        CharSequence q = cVar.q(wallettransaction.fee, true);
                        textView.setText(TextUtils.isEmpty(q) ? qf6.V(null, null, 2131742753, r) : qf6.V(null, null, 2131742752, r, q));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ z82(boolean[] zArr, p85 p85Var, boolean[] zArr2, b61 b61Var, boolean z, c cVar, TextView textView, vo7 vo7Var, stb stbVar) {
        this.b = zArr;
        this.f = p85Var;
        this.g = zArr2;
        this.c = b61Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = vo7Var;
        this.e = stbVar;
    }
}
