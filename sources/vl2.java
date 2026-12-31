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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class vl2 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new vl2());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        wl2 wl2Var = (wl2) view;
        boolean z2 = false;
        wl2Var.setGrid(affVar.v == 1);
        wud wudVar = (wud) affVar.H;
        TextView textView = wl2Var.d;
        TextView textView2 = wl2Var.c;
        wf0 wf0Var = wl2Var.b;
        tq5 tq5Var = null;
        if (TextUtils.isEmpty(wudVar.name)) {
            textView2.setText(rf6.M0(2131742582, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wudVar.name);
            int indexOf = wudVar.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new ul2((byte) 0), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = wl2.b(wudVar, "Model");
        String b3 = wl2.b(wudVar, "Backdrop");
        if (TextUtils.isEmpty(b2) || TextUtils.isEmpty(b3)) {
            textView.setText(wudVar.description);
        } else {
            textView.setText(rf6.V(null, null, 2131742580, b2, b3));
        }
        tq5 c = wl2.c(wudVar, !wl2Var.f);
        int u0 = ave.u0(ave.s6, wl2Var.a);
        Drawable mutate = wl2Var.getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        ShapeDrawable Z = ave.Z(pm.M(wl2Var.f ? 11.0f : 8.0f), ave.q1(0.1f, u0));
        in2 in2Var = new in2(Z, mutate);
        wl2Var.h = mutate;
        wl2Var.n = Z;
        wl2Var.r = u0;
        if (c == null) {
            wf0Var.setImageDrawable(in2Var);
        } else if (wl2Var.f) {
            if (wudVar.image_small != null && wudVar.image != null) {
                tq5Var = wl2.c(wudVar, true);
            }
            wf0Var.a.X(c, "160_160", tq5Var, "100_100", in2Var, 0L, null, wudVar, 0);
            wf0Var.f();
        } else {
            wf0Var.n(c, "46_46", in2Var, wudVar);
        }
        if (z && !wl2Var.f) {
            z2 = true;
        }
        wl2Var.e = z2;
        wl2Var.updateColors();
        wl2Var.invalidate();
    }

    @Override // zef
    public final boolean c(aff affVar, aff affVar2) {
        if (!e(affVar, affVar2)) {
            return false;
        }
        wud wudVar = (wud) affVar.H;
        wud wudVar2 = (wud) affVar2.H;
        if (wudVar != wudVar2) {
            return wudVar != null && wudVar2 != null && Objects.equals(wudVar.name, wudVar2.name) && Objects.equals(wudVar.image, wudVar2.image) && Objects.equals(wudVar.image_small, wudVar2.image_small) && Objects.equals(wudVar.description, wudVar2.description) && Objects.equals(wudVar.attributes, wudVar2.attributes) && wudVar.extra == wudVar2.extra;
        }
        return true;
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new wl2(context, wueVar);
    }

    @Override // zef
    public final boolean e(aff affVar, aff affVar2) {
        wud wudVar = (wud) affVar.H;
        wud wudVar2 = (wud) affVar2.H;
        return (wudVar == null || wudVar2 == null) ? wudVar == wudVar2 : TextUtils.equals(wudVar.address, wudVar2.address);
    }

    @Override // zef
    public final boolean f() {
        return true;
    }
}
