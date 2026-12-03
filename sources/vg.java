// default package

import android.content.Context;
import android.os.SystemClock;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg implements jic {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vg(int i, long j, x73 x73Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = x73Var;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.d;
        int i = this.c;
        byte b2 = 0;
        Object obj3 = this.f;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                TLRPC.Photo photo = (TLRPC.Photo) obj5;
                Context context = (Context) obj4;
                x73 x73Var = (x73) obj3;
                Integer num = (Integer) obj;
                TL_account.reportProfilePhoto reportprofilephoto = new TL_account.reportProfilePhoto();
                reportprofilephoto.peer = ah7.s1(i).j1(j);
                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                tL_inputPhoto.id = photo.id;
                tL_inputPhoto.file_reference = photo.file_reference;
                tL_inputPhoto.access_hash = photo.access_hash;
                reportprofilephoto.photo_id = tL_inputPhoto;
                reportprofilephoto.message = "";
                if (num.intValue() == 0) {
                    reportprofilephoto.reason = new TLRPC.TL_inputReportReasonSpam();
                } else if (num.intValue() == 1) {
                    reportprofilephoto.reason = new TLRPC.TL_inputReportReasonViolence();
                } else if (num.intValue() == 2) {
                    reportprofilephoto.reason = new TLRPC.TL_inputReportReasonChildAbuse();
                } else if (num.intValue() == 5) {
                    reportprofilephoto.reason = new TLRPC.TL_inputReportReasonPornography();
                } else if (num.intValue() == 3) {
                    reportprofilephoto.reason = new TLRPC.TL_inputReportReasonIllegalDrugs();
                } else if (num.intValue() == 4) {
                    reportprofilephoto.reason = new TLRPC.TL_inputReportReasonPersonalDetails();
                }
                ConnectionsManager.getInstance(i).sendRequest(reportprofilephoto, null);
                new c41(n21.a(context), x73Var).E(x73Var).j();
                break;
            case 1:
                Context context2 = (Context) obj4;
                stb stbVar = (stb) obj5;
                o05 o05Var = (o05) obj3;
                uy4 uy4Var = (uy4) obj;
                if (uy4Var != null) {
                    int i2 = this.c;
                    ygc.h(i2);
                    long n = vh3.n(uy4Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        vz vzVar = new vz(context2, i2, uy4Var, j2, o05Var);
                        TLObject X1 = n >= 0 ? ah7.s1(i2).X1(Long.valueOf(n)) : ah7.s1(i2).M0(Long.valueOf(-n));
                        TLObject X12 = j2 >= 0 ? ah7.s1(i2).X1(Long.valueOf(j2)) : ah7.s1(i2).M0(Long.valueOf(-j2));
                        LinearLayout i3 = ep9.i(context2, 1);
                        i3.addView(new p0b(context2, X1, X12), sye.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        es7.i(textView);
                        textView.setText(qf6.M0(2131750258, null));
                        int i4 = wtb.j5;
                        zt2.t(textView, i4, stbVar, 1, 20.0f);
                        textView.setGravity(qf6.a0 ? 5 : 3);
                        i3.addView(textView, sye.d(-2, -2.0f, (qf6.a0 ? 5 : 3) | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        uub.X(textView2, i4, stbVar);
                        textView2.setTextSize(1, 16.0f);
                        ep9.q(null, null, 2131750257, new Object[]{vh3.s(n), vh3.s(j2)}, textView2);
                        i3.addView(textView2, sye.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context2);
                        alertDialog$Builder.n(i3);
                        alertDialog$Builder.j(qf6.M0(2131751728, null), new m0(vzVar, (byte) 23));
                        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                        alertDialog$Builder.a.show();
                        break;
                    } else if (uy4Var.e.bid_date > 0 && !uy4Var.f()) {
                        tz tzVar = new tz(context2, stbVar, null, uy4Var);
                        tzVar.e2 = o05Var;
                        tzVar.show();
                        break;
                    } else {
                        new e00(context2, stbVar, j2, uy4Var.d, o05Var).show();
                        break;
                    }
                }
                break;
            case 2:
                t85 t85Var = (t85) obj5;
                qic qicVar = (qic) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    qicVar.a(t85.z(tL_error, "submitResponse"));
                    break;
                } else {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j3 = this.d;
                    int i5 = this.c;
                    if (!optBoolean) {
                        t85Var.d(i5, j3, qicVar);
                        break;
                    } else {
                        TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                        tonconnectclosesession.session_id = j3;
                        t85Var.f.sendRequestTyped(tonconnectclosesession, new qc(b2), new i85(t85Var, qicVar, j3, i5, (byte) 1));
                        break;
                    }
                }
                break;
            default:
                g59 g59Var = (g59) obj5;
                f59 f59Var = (f59) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (g59Var.x == ((int[]) obj4)[0]) {
                    g59Var.x = 0;
                }
                if (f59Var != null && g59.h(i).get(j) == f59Var) {
                    if (tL_error2 == null) {
                        f59Var.b = SystemClock.elapsedRealtime();
                    } else {
                        g59.h(i).remove(j);
                    }
                }
                if (tL_error2 != null) {
                    ve4.d("QrShare: setShareTheme " + tL_error2.text);
                    if (!g59Var.F) {
                        q59 q59Var = g59Var.b;
                        q59Var.getClass();
                        q59Var.d1(R.drawable.msg_warning, qf6.M0(2131751062, null), null);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ vg(t85 t85Var, qic qicVar, JSONObject jSONObject, long j, int i) {
        this.e = t85Var;
        this.b = qicVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public /* synthetic */ vg(g59 g59Var, int[] iArr, f59 f59Var, int i, long j) {
        this.e = g59Var;
        this.b = iArr;
        this.f = f59Var;
        this.c = i;
        this.d = j;
    }

    public /* synthetic */ vg(Context context, stb stbVar, int i, long j, o05 o05Var) {
        this.b = context;
        this.e = stbVar;
        this.c = i;
        this.d = j;
        this.f = o05Var;
    }
}
