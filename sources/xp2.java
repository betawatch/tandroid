// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class xp2 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new xp2());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        yp2 yp2Var = (yp2) view;
        boolean z2 = false;
        yp2Var.setGrid(lceVar.v == 1);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) lceVar.H;
        TextView textView = yp2Var.d;
        TextView textView2 = yp2Var.c;
        vg0 vg0Var = yp2Var.b;
        oz5 oz5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(qo6.M0(2131742619, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nftitem.name);
            int indexOf = nftitem.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new wp2(), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = yp2.b(nftitem, "Model");
        String b3 = yp2.b(nftitem, "Backdrop");
        if (TextUtils.isEmpty(b2) || TextUtils.isEmpty(b3)) {
            textView.setText(nftitem.description);
        } else {
            textView.setText(qo6.V(null, null, 2131742617, b2, b3));
        }
        oz5 c = yp2.c(nftitem, !yp2Var.f);
        int u0 = ord.u0(ord.s6, yp2Var.a);
        Drawable mutate = yp2Var.getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        ShapeDrawable Z = ord.Z(an.M(yp2Var.f ? 11.0f : 8.0f), ord.q1(0.1f, u0));
        kr2 kr2Var = new kr2(Z, mutate);
        yp2Var.h = mutate;
        yp2Var.n = Z;
        yp2Var.r = u0;
        if (c == null) {
            vg0Var.setImageDrawable(kr2Var);
        } else if (yp2Var.f) {
            if (nftitem.image_small != null && nftitem.image != null) {
                oz5Var = yp2.c(nftitem, true);
            }
            vg0Var.a.Y(c, "160_160", oz5Var, "100_100", kr2Var, 0L, null, nftitem, 0);
            vg0Var.f();
        } else {
            vg0Var.m(c, "46_46", kr2Var, nftitem);
        }
        if (z && !yp2Var.f) {
            z2 = true;
        }
        yp2Var.e = z2;
        yp2Var.updateColors();
        yp2Var.invalidate();
    }

    @Override // kce
    public final boolean c(lce lceVar, lce lceVar2) {
        if (!e(lceVar, lceVar2)) {
            return false;
        }
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) lceVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) lceVar2.H;
        if (nftitem != nftitem2) {
            return nftitem != null && nftitem2 != null && Objects.equals(nftitem.name, nftitem2.name) && Objects.equals(nftitem.image, nftitem2.image) && Objects.equals(nftitem.image_small, nftitem2.image_small) && Objects.equals(nftitem.description, nftitem2.description) && Objects.equals(nftitem.attributes, nftitem2.attributes) && nftitem.extra == nftitem2.extra;
        }
        return true;
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new yp2(context, krdVar);
    }

    @Override // kce
    public final boolean e(lce lceVar, lce lceVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) lceVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) lceVar2.H;
        return (nftitem == null || nftitem2 == null) ? nftitem == nftitem2 : TextUtils.equals(nftitem.address, nftitem2.address);
    }

    @Override // kce
    public final boolean f() {
        return true;
    }
}
