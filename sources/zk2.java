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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class zk2 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new zk2());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        al2 al2Var = (al2) view;
        boolean z2 = false;
        al2Var.setGrid(zefVar.v == 1);
        bvd bvdVar = (bvd) zefVar.H;
        TextView textView = al2Var.d;
        TextView textView2 = al2Var.c;
        vf0 vf0Var = al2Var.b;
        vo5 vo5Var = null;
        if (TextUtils.isEmpty(bvdVar.name)) {
            textView2.setText(md6.M0(2131742520, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bvdVar.name);
            int indexOf = bvdVar.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new yk2((byte) 0), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = al2.b(bvdVar, "Model");
        String b3 = al2.b(bvdVar, "Backdrop");
        if (TextUtils.isEmpty(b2) || TextUtils.isEmpty(b3)) {
            textView.setText(bvdVar.description);
        } else {
            textView.setText(md6.V(null, null, 2131742518, b2, b3));
        }
        vo5 c = al2.c(bvdVar, !al2Var.f);
        int u0 = eve.u0(eve.s6, al2Var.a);
        Drawable mutate = al2Var.getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        ShapeDrawable Z = eve.Z(pm.M(al2Var.f ? 11.0f : 8.0f), eve.q1(0.1f, u0));
        mm2 mm2Var = new mm2(Z, mutate);
        al2Var.h = mutate;
        al2Var.n = Z;
        al2Var.r = u0;
        if (c == null) {
            vf0Var.setImageDrawable(mm2Var);
        } else if (al2Var.f) {
            if (bvdVar.image_small != null && bvdVar.image != null) {
                vo5Var = al2.c(bvdVar, true);
            }
            vf0Var.a.X(c, "160_160", vo5Var, "100_100", mm2Var, 0L, null, bvdVar, 0);
            vf0Var.g();
        } else {
            vf0Var.m(c, "46_46", mm2Var, bvdVar);
        }
        if (z && !al2Var.f) {
            z2 = true;
        }
        al2Var.e = z2;
        al2Var.updateColors();
        al2Var.invalidate();
    }

    @Override // yef
    public final boolean c(zef zefVar, zef zefVar2) {
        if (!e(zefVar, zefVar2)) {
            return false;
        }
        bvd bvdVar = (bvd) zefVar.H;
        bvd bvdVar2 = (bvd) zefVar2.H;
        if (bvdVar != bvdVar2) {
            return bvdVar != null && bvdVar2 != null && Objects.equals(bvdVar.name, bvdVar2.name) && Objects.equals(bvdVar.image, bvdVar2.image) && Objects.equals(bvdVar.image_small, bvdVar2.image_small) && Objects.equals(bvdVar.description, bvdVar2.description) && Objects.equals(bvdVar.attributes, bvdVar2.attributes) && bvdVar.extra == bvdVar2.extra;
        }
        return true;
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new al2(context, aveVar);
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        bvd bvdVar = (bvd) zefVar.H;
        bvd bvdVar2 = (bvd) zefVar2.H;
        return (bvdVar == null || bvdVar2 == null) ? bvdVar == bvdVar2 : TextUtils.equals(bvdVar.address, bvdVar2.address);
    }

    @Override // yef
    public final boolean f() {
        return true;
    }
}
