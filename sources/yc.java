// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yc extends LinearLayout implements a38 {
    public static final /* synthetic */ int h = 0;
    public final int a;
    public final e b;
    public final krd c;
    public final xc d;
    public int e;
    public boolean f;

    public yc(Context context, int i, e eVar, krd krdVar) {
        super(context);
        this.e = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.a = i;
        this.b = eVar;
        this.c = krdVar;
        setOrientation(0);
        setGravity(16);
        xc xcVar = new xc(this, context);
        this.d = xcVar;
        xcVar.setOnClickListener(new j1(this, (byte) 7));
        m6h.b(xcVar, 0.05f, 1.2f);
        addView(xcVar, tzg.r(-2, 26, 16));
        a();
    }

    public final void a() {
        String M0;
        qc c = qc.c(this.a);
        TL_agent.settings settingsVar = c.d;
        int i = ord.Fe;
        krd krdVar = this.c;
        int u0 = ord.u0(i, krdVar);
        String str = settingsVar == null ? null : !TextUtils.isEmpty(settingsVar.model_name) ? settingsVar.model_name : settingsVar.model;
        xc xcVar = this.d;
        TextView textView = xcVar.a;
        TextView textView2 = xcVar.b;
        if (TextUtils.isEmpty(str)) {
            str = qo6.M0(2131754273, null);
        }
        textView.setText(str);
        xcVar.a.setTextColor(u0);
        String b = c.b();
        b.getClass();
        switch (b) {
            case "expert":
                M0 = qo6.M0(2131754279, null);
                break;
            case "fast":
                M0 = qo6.M0(2131754278, null);
                break;
            case "ultra":
                M0 = qo6.M0(2131754275, null);
                break;
            default:
                M0 = qo6.M0(2131754277, null);
                break;
        }
        textView2.setText(M0);
        textView2.setTextColor(ord.q1(0.5f, u0));
        textView2.setVisibility((settingsVar == null || !settingsVar.effort_supported) ? 8 : 0);
        if (!this.f || xcVar.getBackground() != null) {
            this.f = true;
            int M = an.M(13.0f);
            int q1 = ord.q1(0.06f, ord.u0(i, krdVar));
            int q12 = ord.q1(0.12f, u0);
            xcVar.setBackground(ord.h0(M, M, M, M, q1, q12, q12));
        }
        xcVar.requestLayout();
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fd fdVar;
        if (i == e38.g4) {
            a();
            e eVar = this.b;
            if (!(eVar instanceof rx1) || (fdVar = ((rx1) eVar).xc) == null) {
                return;
            }
            bd bdVar = fdVar.H;
            if (fdVar.c.g(fdVar)) {
                bdVar.c();
                bdVar.d(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(this.a).a(this, e38.g4);
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.a).n(this, e38.g4);
    }

    public void setChipMaxWidth(int i) {
        if (this.e != i) {
            this.e = i;
            this.d.requestLayout();
        }
    }
}
