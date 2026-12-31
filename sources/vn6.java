// default package

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vn6 extends LinearLayout implements ss7 {
    public final wf0 a;
    public final int b;

    public vn6(Context context) {
        super(context);
        this.b = zhf.w0;
        setPadding(0, pm.M(12.0f), 0, pm.M(12.0f));
        setOrientation(1);
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        addView(wf0Var, g2i.t(ws7.o1, ws7.o1, 49, 0, 2, 0, 0));
    }

    public final void a() {
        int i = this.b;
        dpd r0 = cw6.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = cw6.e0(i).p0("tg_placeholders_android");
        }
        dpd dpdVar = r0;
        if (dpdVar == null || dpdVar.documents.size() < 4) {
            cw6.e0(i).f1("tg_placeholders_android", false, dpdVar == null);
        } else {
            TLRPC.Document document = dpdVar.documents.get(3);
            this.a.o(tq5.c(document), "104_104", "tgs", lr3.f(document, ave.U6, 1.0f, null), dpdVar);
        }
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        ws7.f(this.b).b(this, ws7.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.b).n(this, ws7.A0);
    }
}
