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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class wp2 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new wp2());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        xp2 xp2Var = (xp2) view;
        boolean z2 = false;
        xp2Var.setGrid(zaeVar.v == 1);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) zaeVar.H;
        TextView textView = xp2Var.d;
        TextView textView2 = xp2Var.c;
        vg0 vg0Var = xp2Var.b;
        mz5 mz5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(oo6.M0(2131742619, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nftitem.name);
            int indexOf = nftitem.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new vp2(), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = xp2.b(nftitem, "Model");
        String b3 = xp2.b(nftitem, "Backdrop");
        if (TextUtils.isEmpty(b2) || TextUtils.isEmpty(b3)) {
            textView.setText(nftitem.description);
        } else {
            textView.setText(oo6.V(null, null, 2131742617, b2, b3));
        }
        mz5 c = xp2.c(nftitem, !xp2Var.f);
        int u0 = fqd.u0(fqd.s6, xp2Var.a);
        Drawable mutate = xp2Var.getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        ShapeDrawable Z = fqd.Z(an.M(xp2Var.f ? 11.0f : 8.0f), fqd.q1(0.1f, u0));
        jr2 jr2Var = new jr2(Z, mutate);
        xp2Var.h = mutate;
        xp2Var.n = Z;
        xp2Var.r = u0;
        if (c == null) {
            vg0Var.setImageDrawable(jr2Var);
        } else if (xp2Var.f) {
            if (nftitem.image_small != null && nftitem.image != null) {
                mz5Var = xp2.c(nftitem, true);
            }
            vg0Var.a.Y(c, "160_160", mz5Var, "100_100", jr2Var, 0L, null, nftitem, 0);
            vg0Var.f();
        } else {
            vg0Var.m(c, "46_46", jr2Var, nftitem);
        }
        if (z && !xp2Var.f) {
            z2 = true;
        }
        xp2Var.e = z2;
        xp2Var.updateColors();
        xp2Var.invalidate();
    }

    @Override // yae
    public final boolean c(zae zaeVar, zae zaeVar2) {
        if (!e(zaeVar, zaeVar2)) {
            return false;
        }
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) zaeVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) zaeVar2.H;
        if (nftitem != nftitem2) {
            return nftitem != null && nftitem2 != null && Objects.equals(nftitem.name, nftitem2.name) && Objects.equals(nftitem.image, nftitem2.image) && Objects.equals(nftitem.image_small, nftitem2.image_small) && Objects.equals(nftitem.description, nftitem2.description) && Objects.equals(nftitem.attributes, nftitem2.attributes) && nftitem.extra == nftitem2.extra;
        }
        return true;
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new xp2(context, bqdVar);
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) zaeVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) zaeVar2.H;
        return (nftitem == null || nftitem2 == null) ? nftitem == nftitem2 : TextUtils.equals(nftitem.address, nftitem2.address);
    }

    @Override // yae
    public final boolean f() {
        return true;
    }
}
