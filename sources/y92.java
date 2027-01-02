// default package

import android.widget.LinearLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y92 extends LinearLayout implements fq7 {
    public vf0 a;
    public ic6 b;
    public int c;

    public final void a() {
        vf0 vf0Var = this.a;
        int i = this.c;
        jpd r0 = ut6.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = ut6.e0(i).p0("tg_placeholders_android");
        }
        jpd jpdVar = r0;
        if (jpdVar != null && jpdVar.documents.size() >= 3) {
            vf0Var.n(vo5.b(jpdVar.documents.get(2)), "104_104", "tgs", this.b, jpdVar);
        } else {
            ut6.e0(i).f1("tg_placeholders_android", false, jpdVar == null);
            vf0Var.setImageDrawable(this.b);
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        jq7.f(this.c).b(this, jq7.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.c).n(this, jq7.A0);
    }
}
