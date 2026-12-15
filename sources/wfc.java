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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class wfc extends vy0 {
    public final int h1;
    public final GradientDrawable i1;
    public final kgc j1;
    public int k1;

    public wfc(Context context, e eVar, kgc kgcVar, yxb yxbVar) {
        super(1, yxbVar, context, true);
        this.h1 = bm.M(12.0f);
        this.i1 = new GradientDrawable();
        vfc vfcVar = new vfc(this, context);
        vfcVar.addView(kgcVar, h3f.c(-1.0f, -1));
        this.b = vfcVar;
        this.j1 = kgcVar;
        kgcVar.setParentFragment(eVar);
        kgcVar.setOnScrollListener(new tfc(this));
    }

    @Override // vy0
    public final boolean A() {
        return false;
    }

    @Override // vy0
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        kgc kgcVar = this.j1;
        Objects.requireNonNull(kgcVar);
        b20 b20Var = new b20(kgcVar, (byte) 24);
        zfc zfcVar = kgcVar.h;
        arrayList.add(new gzb(zfcVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.I5));
        arrayList.add(new gzb(zfcVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.K5));
        jgc jgcVar = kgcVar.s;
        agc agcVar = kgcVar.n;
        jgcVar.getClass();
        ec4.a(arrayList, b20Var);
        arrayList.add(new gzb(agcVar, 4, new Class[]{bc4.class}, new String[]{"delButton"}, (Drawable[]) null, (fzb) null, cyb.Ai));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, cyb.wi));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, cyb.zi));
        xeb xebVar = kgcVar.w;
        xebVar.getClass();
        ec4.a(arrayList, b20Var);
        int i = cyb.Ff;
        arrayList.add(new gzb(agcVar, 4, new Class[]{rdb.class}, new String[]{"textView"}, (Drawable[]) null, (fzb) null, i));
        arrayList.add(new gzb(agcVar, 4, new Class[]{rdb.class}, new String[]{"urlTextView"}, (Drawable[]) null, (fzb) null, i));
        arrayList.add(new gzb(agcVar, 8, new Class[]{rdb.class}, new String[]{"buttonView"}, (Drawable[]) null, (fzb) null, cyb.Hf));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, cyb.Gf));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i));
        ImageView imageView = xebVar.M;
        int i2 = cyb.xf;
        arrayList.add(new gzb(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i2));
        arrayList.add(new gzb(xebVar.N, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i2));
        arrayList.add(new gzb(kgcVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.P5));
        arrayList.add(new gzb(kgcVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.b5));
        return arrayList;
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public void dismiss() {
        super.dismiss();
        kgc kgcVar = this.j1;
        rv7 f = rv7.f(kgcVar.a);
        f.n(kgcVar, rv7.z0);
        f.n(kgcVar, rv7.B0);
        rv7.e().k(rv7.m1, 2);
    }

    @Override // vy0
    public final void n0(boolean z) {
        this.p0 = true;
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        super.show();
        rv7.e().k(rv7.l1, 2);
    }

    @Override // vy0
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.rj));
        hashSet.add(Integer.valueOf(cyb.b5));
    }
}
