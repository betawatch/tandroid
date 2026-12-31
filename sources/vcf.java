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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class vcf extends sy0 {
    public final int k1;
    public final GradientDrawable l1;
    public final edf m1;
    public int n1;

    public vcf(Context context, e eVar, edf edfVar, wue wueVar) {
        super(1, wueVar, context, true);
        this.k1 = pm.M(12.0f);
        this.l1 = new GradientDrawable();
        ucf ucfVar = new ucf(this, context);
        ucfVar.addView(edfVar, g2i.c(-1.0f, -1));
        this.b = ucfVar;
        this.m1 = edfVar;
        edfVar.setParentFragment(eVar);
        edfVar.setOnScrollListener(new scf(this));
    }

    @Override // sy0
    public final ArrayList N() {
        ArrayList arrayList = new ArrayList();
        edf edfVar = this.m1;
        Objects.requireNonNull(edfVar);
        q20 q20Var = new q20(edfVar, (byte) 24);
        xcf xcfVar = edfVar.h;
        arrayList.add(new dwe(xcfVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.I5));
        arrayList.add(new dwe(xcfVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.K5));
        ddf ddfVar = edfVar.s;
        mx mxVar = edfVar.n;
        ddfVar.getClass();
        xa4.a(arrayList, q20Var);
        arrayList.add(new dwe(mxVar, 4, new Class[]{va4.class}, new String[]{"delButton"}, (Drawable[]) null, (cwe) null, ave.Ai));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, ave.wi));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, ave.zi));
        p7b p7bVar = edfVar.w;
        p7bVar.getClass();
        xa4.a(arrayList, q20Var);
        int i = ave.Ff;
        arrayList.add(new dwe(mxVar, 4, new Class[]{n6b.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(mxVar, 4, new Class[]{n6b.class}, new String[]{"urlTextView"}, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(mxVar, 8, new Class[]{n6b.class}, new String[]{"buttonView"}, (Drawable[]) null, (cwe) null, ave.Hf));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, ave.Gf));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, i));
        ImageView imageView = p7bVar.P;
        int i2 = ave.xf;
        arrayList.add(new dwe(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(p7bVar.Q, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(edfVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.P5));
        arrayList.add(new dwe(edfVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b5));
        return arrayList;
    }

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
    public void dismiss() {
        super.dismiss();
        edf edfVar = this.m1;
        ws7 f = ws7.f(edfVar.a);
        f.n(edfVar, ws7.z0);
        f.n(edfVar, ws7.B0);
        ws7.e().k(ws7.m1, 2);
    }

    @Override // sy0
    public final void n0(boolean z) {
        this.s0 = true;
    }

    @Override // sy0, android.app.Dialog
    public final void show() {
        super.show();
        ws7.e().k(ws7.l1, 2);
    }

    @Override // sy0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.rj));
        hashSet.add(Integer.valueOf(ave.b5));
    }

    @Override // sy0
    public final boolean z() {
        return false;
    }
}
