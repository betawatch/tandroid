// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class wcf extends ny0 {
    public final int k1;
    public final GradientDrawable l1;
    public final ddf m1;
    public int n1;

    public wcf(Context context, e eVar, ddf ddfVar, ave aveVar) {
        super(1, aveVar, context, true);
        this.k1 = pm.M(12.0f);
        this.l1 = new GradientDrawable();
        vcf vcfVar = new vcf(this, context);
        vcfVar.addView(ddfVar, f2i.c(-1.0f, -1));
        this.b = vcfVar;
        this.m1 = ddfVar;
        ddfVar.setParentFragment(eVar);
        ddfVar.setOnScrollListener(new tcf(this));
    }

    @Override // ny0
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        ddf ddfVar = this.m1;
        Objects.requireNonNull(ddfVar);
        p20 p20Var = new p20(ddfVar, (byte) 24);
        ycf ycfVar = ddfVar.h;
        arrayList.add(new hwe(ycfVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.I5));
        arrayList.add(new hwe(ycfVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.K5));
        cdf cdfVar = ddfVar.s;
        mx mxVar = ddfVar.n;
        cdfVar.getClass();
        f94.a(arrayList, p20Var);
        arrayList.add(new hwe(mxVar, 4, new Class[]{d94.class}, new String[]{"delButton"}, (Drawable[]) null, (gwe) null, eve.Ai));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, p20Var, eve.wi));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, p20Var, eve.zi));
        k2b k2bVar = ddfVar.w;
        k2bVar.getClass();
        f94.a(arrayList, p20Var);
        int i = eve.Ff;
        arrayList.add(new hwe(mxVar, 4, new Class[]{n1b.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(mxVar, 4, new Class[]{n1b.class}, new String[]{"urlTextView"}, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(mxVar, 8, new Class[]{n1b.class}, new String[]{"buttonView"}, (Drawable[]) null, (gwe) null, eve.Hf));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, p20Var, eve.Gf));
        arrayList.add(new hwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, p20Var, i));
        ImageView imageView = k2bVar.P;
        int i2 = eve.xf;
        arrayList.add(new hwe(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(k2bVar.Q, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(ddfVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.P5));
        arrayList.add(new hwe(ddfVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.b5));
        return arrayList;
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public void dismiss() {
        super.dismiss();
        ddf ddfVar = this.m1;
        jq7 f = jq7.f(ddfVar.a);
        f.n(ddfVar, jq7.z0);
        f.n(ddfVar, jq7.B0);
        jq7.e().k(jq7.m1, 2);
    }

    @Override // ny0
    public final void o0(boolean z) {
        this.s0 = true;
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        super.show();
        jq7.e().k(jq7.l1, 2);
    }

    @Override // ny0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.rj));
        hashSet.add(Integer.valueOf(eve.b5));
    }

    @Override // ny0
    public final boolean z() {
        return false;
    }
}
