// default package

import android.app.Activity;
import android.content.SharedPreferences;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf implements yjf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Serializable h;

    public /* synthetic */ wf(int i, long j, wue wueVar, yjf yjfVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.c = i;
        this.d = arrayList;
        this.b = j;
        this.e = activity;
        this.f = wueVar;
        this.g = yjfVar;
        this.h = hashMap;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        Serializable serializable = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj5;
                Activity activity = (Activity) obj4;
                wue wueVar = (wue) obj3;
                yjf yjfVar = (yjf) obj2;
                HashMap hashMap = (HashMap) serializable;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                int i = this.c;
                if (booleanValue) {
                    SharedPreferences.Editor edit = gg7.w1(i).d4.edit();
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = arrayList.get(i2);
                        i2++;
                        Long l = (Long) obj6;
                        long longValue = l.longValue();
                        long Q1 = gg7.w1(i).Q1(longValue);
                        if (Q1 <= 0 && longValue > 0) {
                            Q1 = nth.j(gg7.w1(i).R2(longValue));
                        }
                        edit.putLong(qp8.n(longValue, "ask_paid_message_", "_price"), Q1);
                        l0b.v(i, false).O.put(l, Long.valueOf(System.currentTimeMillis()));
                    }
                    edit.apply();
                }
                jg jgVar = new jg(i, this.b, wueVar, yjfVar, activity, arrayList, hashMap);
                if (!l0b.v(i, false).e) {
                    l0b v = l0b.v(i, false);
                    v.e = false;
                    v.n(jgVar, false, true);
                    v.e = true;
                    break;
                } else {
                    jgVar.run();
                    break;
                }
            case 1:
                ig2 ig2Var = (ig2) obj5;
                TLObject tLObject = (TLObject) obj4;
                jqb jqbVar = (jqb) obj3;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) obj2;
                String str = (String) serializable;
                int intValue = ((Integer) obj).intValue();
                boolean[] zArr = new boolean[1];
                boolean z = (tLObject instanceof TLRPC.TL_channelParticipantAdmin) || (tLObject instanceof msb);
                long j = ig2Var.Q;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = ig2Var.H;
                long j2 = this.b;
                rf2 rf2Var = new rf2(ig2Var, j2, j, jqbVar, tL_chatBannedRights2, tL_chatBannedRights, str, intValue, zArr, j2);
                rf2Var.b1 = new sf2(ig2Var, intValue, j2, this.c, z, zArr);
                ig2Var.presentFragment(rf2Var);
                break;
            default:
                String str2 = LaunchActivity.I1;
                pfe pfeVar = new pfe();
                int i3 = this.c;
                pfeVar.bot = gg7.w1(i3).s1(this.b);
                pfeVar.enabled = true;
                pfeVar.write_allowed = true;
                ConnectionsManager.getInstance(i3).sendRequest(pfeVar, new bv((LaunchActivity) obj5, i3, (jl3) obj4, (e) obj3, (s8d) obj2, (String) serializable), 66);
                break;
        }
    }

    public /* synthetic */ wf(ig2 ig2Var, long j, int i, TLObject tLObject, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.d = ig2Var;
        this.b = j;
        this.c = i;
        this.e = tLObject;
        this.f = jqbVar;
        this.g = tL_chatBannedRights;
        this.h = str;
    }

    public /* synthetic */ wf(LaunchActivity launchActivity, int i, long j, jl3 jl3Var, e eVar, s8d s8dVar, String str) {
        this.d = launchActivity;
        this.c = i;
        this.b = j;
        this.e = jl3Var;
        this.f = eVar;
        this.g = s8dVar;
        this.h = str;
    }
}
