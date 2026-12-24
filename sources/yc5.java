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
import org.telegram.tlgen.TLMethod_phone_createGroupCall;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yc5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ yc5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
                jg5 jg5Var = (jg5) obj7;
                uz7 uz7Var = (uz7) obj6;
                se5 se5Var = (se5) obj5;
                te5 te5Var = (te5) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                k5 k5Var = (k5) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                jg5Var.M2 = ofFloat;
                ofFloat.setDuration(600L);
                jg5Var.M2.addUpdateListener(new kd4(jg5Var, (byte) 14));
                jg5Var.M2.addListener(new ve5(jg5Var));
                jg5Var.M2.start();
                boolean W = bf2.W(jg5Var.O2);
                ud5 ud5Var = jg5Var.T2;
                if (W) {
                    ud5Var.b(wi6.M0(2131742920, null), true);
                } else {
                    ud5Var.b(wi6.M0(2131742779, null), true);
                }
                Calendar calendar = Calendar.getInstance();
                boolean g = dk.g(null, null, 0L, 604800L, 3, uz7Var, se5Var, te5Var);
                calendar.setTimeInMillis((uz7Var.getValue() * 86400000) + System.currentTimeMillis());
                calendar.set(11, se5Var.getValue());
                calendar.set(12, te5Var.getValue());
                if (g) {
                    calendar.set(13, 0);
                }
                jg5Var.Y3 = (int) (calendar.getTimeInMillis() / 1000);
                jg5Var.F1(false);
                TLMethod_phone_createGroupCall tLMethod_phone_createGroupCall = new TLMethod_phone_createGroupCall();
                tLMethod_phone_createGroupCall.peer = pk7.n1(chat);
                tLMethod_phone_createGroupCall.random_id = Utilities.b.nextInt();
                tLMethod_phone_createGroupCall.schedule_date = jg5Var.Y3;
                tLMethod_phone_createGroupCall.flags |= 2;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_phone_createGroupCall, new mo0((Object) jg5Var, (Object) chat, (Object) inputPeer, (byte) 28), 2);
                break;
            case 1:
                ((VideoAds) obj7).lambda$show$17((b41) obj6, (TLRPC.TL_sponsoredMessage) obj5, (Context) obj4, (k0c) obj3, (VideoAds.AdLayout) obj2, (urc) obj, view);
                break;
            default:
                l61 l61Var = (l61) obj7;
                w3d w3dVar = (w3d) obj6;
                xpc xpcVar = (xpc) obj5;
                String[] strArr = (String[]) obj4;
                boolean[] zArr = (boolean[]) obj3;
                ct7[] ct7VarArr = (ct7[]) obj2;
                k0c k0cVar = (k0c) obj;
                if (!l61Var.R) {
                    if (w3dVar != null && w3dVar.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                        bm.F3(w3dVar);
                        break;
                    } else {
                        l61Var.setLoading(true);
                        xpcVar.a(strArr[0], Boolean.valueOf(zArr[0]), new dv7((Object) l61Var, (Object) ct7VarArr, (Object) k0cVar, (byte) 19));
                        break;
                    }
                }
                break;
        }
    }
}
