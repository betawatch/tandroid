// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yg1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ e61 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ w8d d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ny0 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ ave n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object w;

    public /* synthetic */ yg1(e61 e61Var, xqe xqeVar, rd7 rd7Var, long j, w8d w8dVar, String[] strArr, int i, ny0 ny0Var, boolean z, ave aveVar) {
        this.b = e61Var;
        this.r = xqeVar;
        this.s = rd7Var;
        this.c = j;
        this.d = w8dVar;
        this.w = strArr;
        this.e = i;
        this.f = ny0Var;
        this.h = z;
        this.n = aveVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.w;
        Object obj2 = this.s;
        Object obj3 = this.r;
        switch (b) {
            case 0:
                long[] jArr = (long[]) obj3;
                final zxc zxcVar = (zxc) obj2;
                final Context context = (Context) obj;
                final e61 e61Var = this.b;
                if (!e61Var.U) {
                    e61Var.setLoading(true);
                    final long j = jArr[0];
                    ehe eheVar = new ehe();
                    final int i = this.e;
                    eheVar.bot = rd7.w1(i).s1(zxcVar.bot_id);
                    eheVar.peer = rd7.w1(i).n1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final ny0 ny0Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final ave aveVar = this.n;
                    final w8d w8dVar = this.d;
                    connectionsManager.sendRequest(eheVar, new RequestDelegate() { // from class: sg1
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, bvb bvbVar) {
                            pm.h3(new ug1(e61.this, tLObject, i, j, ny0Var, zxcVar, j2, z, context, aveVar, w8dVar, bvbVar));
                        }
                    });
                    break;
                }
                break;
            default:
                xqe xqeVar = (xqe) obj3;
                jk8 jk8Var = xqeVar.f;
                final rd7 rd7Var = (rd7) obj2;
                String[] strArr = (String[]) obj;
                final e61 e61Var2 = this.b;
                if (!e61Var2.U) {
                    EditTextBoldCursor textView = jk8Var.getTextView();
                    if (textView.getText().toString().trim().length() > 16) {
                        float f = -xqeVar.y;
                        xqeVar.y = f;
                        pm.F3(f, textView, null);
                        yx0.H.a();
                        break;
                    } else {
                        e61Var2.setLoading(true);
                        pm.x1(jk8Var);
                        final x8e x8eVar = new x8e();
                        final long j3 = this.c;
                        x8eVar.peer = rd7Var.n1(j3);
                        final w8d w8dVar2 = this.d;
                        x8eVar.participant = rd7.q1(w8dVar2);
                        x8eVar.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        mc mcVar = new mc((byte) 0);
                        final ny0 ny0Var2 = this.f;
                        final boolean z2 = this.h;
                        final ave aveVar2 = this.n;
                        connectionsManager2.sendRequestTyped(x8eVar, mcVar, new qjf() { // from class: uqe
                            @Override // qjf
                            public final void a(Object obj4, Object obj5) {
                                k8d k8dVar = (k8d) obj4;
                                bvb bvbVar = (bvb) obj5;
                                ny0 ny0Var3 = ny0Var2;
                                if (k8dVar == null) {
                                    if (bvbVar != null) {
                                        qm8.v(ny0Var3.H, aveVar2, bvbVar, false);
                                        e61Var2.setLoading(false);
                                        return;
                                    }
                                    return;
                                }
                                long j4 = -j3;
                                long j5 = w8dVar2.id;
                                x8e x8eVar2 = x8eVar;
                                String str = x8eVar2.rank;
                                rd7 rd7Var2 = rd7.this;
                                rd7Var2.I5(j4, j5, str);
                                rd7Var2.d4(k8dVar, false);
                                ny0Var3.dismiss();
                                e T = LaunchActivity.T();
                                if (TextUtils.isEmpty(x8eVar2.rank) || T == null) {
                                    return;
                                }
                                w31 I = d41.b0(T).I(R.raw.contact_check, md6.M0(z2 ? 2131743639 : 2131743638, null), x8eVar2.rank);
                                c31 c31Var = I.e;
                                if (c31Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                    ((FrameLayout.LayoutParams) c31Var.getLayoutParams()).width = -2;
                                    ((FrameLayout.LayoutParams) c31Var.getLayoutParams()).gravity |= 1;
                                }
                                I.j();
                            }
                        });
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ yg1(e61 e61Var, long[] jArr, int i, zxc zxcVar, ny0 ny0Var, long j, boolean z, Context context, ave aveVar, w8d w8dVar) {
        this.b = e61Var;
        this.r = jArr;
        this.e = i;
        this.s = zxcVar;
        this.f = ny0Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = aveVar;
        this.d = w8dVar;
    }
}
