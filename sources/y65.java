// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.nio.charset.StandardCharsets;
import java.util.Calendar;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y65 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ y65(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
        this.n = obj7;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.n;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        Object obj7 = this.b;
        switch (b) {
            case 0:
                ha5 ha5Var = (ha5) obj7;
                cs7 cs7Var = (cs7) obj6;
                s85 s85Var = (s85) obj5;
                t85 t85Var = (t85) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                k5 k5Var = (k5) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ha5Var.Q2 = ofFloat;
                ofFloat.setDuration(600L);
                ha5Var.Q2.addUpdateListener(new zh4(ha5Var, (byte) 5));
                ha5Var.Q2.addListener(new v85(ha5Var));
                ha5Var.Q2.start();
                boolean W = fd2.W(ha5Var.S2);
                u75 u75Var = ha5Var.X2;
                if (W) {
                    u75Var.b(sc6.M0(2131743091, null), true);
                } else {
                    u75Var.b(sc6.M0(2131742950, null), true);
                }
                Calendar calendar = Calendar.getInstance();
                boolean g = ij.g(null, null, 0L, 604800L, 3, cs7Var, s85Var, t85Var);
                calendar.setTimeInMillis((cs7Var.getValue() * 86400000) + System.currentTimeMillis());
                calendar.set(11, s85Var.getValue());
                calendar.set(12, t85Var.getValue());
                if (g) {
                    calendar.set(13, 0);
                }
                ha5Var.c4 = (int) (calendar.getTimeInMillis() / 1000);
                ha5Var.K1(false);
                TL_phone.createGroupCall creategroupcall = new TL_phone.createGroupCall();
                creategroupcall.peer = ce7.l1(chat);
                creategroupcall.random_id = Utilities.b.nextInt();
                creategroupcall.schedule_date = ha5Var.c4;
                creategroupcall.flags |= 2;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(creategroupcall, new fn0((Object) ha5Var, (Object) chat, (Object) inputPeer, (byte) 28), 2);
                break;
            case 1:
                ((VideoAds) obj7).lambda$show$17((w21) obj6, (TLRPC.TL_sponsoredMessage) obj5, (Context) obj4, (kqb) obj3, (VideoAds.AdLayout) obj2, (vgc) obj, view);
                break;
            default:
                d51 d51Var = (d51) obj7;
                tsc tscVar = (tsc) obj6;
                bfc bfcVar = (bfc) obj5;
                String[] strArr = (String[]) obj4;
                boolean[] zArr = (boolean[]) obj3;
                um7[] um7VarArr = (um7[]) obj2;
                kqb kqbVar = (kqb) obj;
                if (!d51Var.R) {
                    if (tscVar != null && tscVar.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                        gl.C3(tscVar);
                        break;
                    } else {
                        d51Var.setLoading(true);
                        bfcVar.a(strArr[0], Boolean.valueOf(zArr[0]), new uu7((Object) d51Var, (Object) um7VarArr, (Object) kqbVar, (byte) 14));
                        break;
                    }
                }
                break;
        }
    }
}
