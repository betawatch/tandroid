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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf implements xjf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Serializable h;

    public /* synthetic */ wf(int i, long j, ave aveVar, xjf xjfVar, Activity activity, ArrayList arrayList, HashMap hashMap) {
        this.c = i;
        this.d = arrayList;
        this.b = j;
        this.e = activity;
        this.f = aveVar;
        this.g = xjfVar;
        this.h = hashMap;
    }

    @Override // xjf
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
                ave aveVar = (ave) obj3;
                xjf xjfVar = (xjf) obj2;
                HashMap hashMap = (HashMap) serializable;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                int i = this.c;
                if (booleanValue) {
                    SharedPreferences.Editor edit = rd7.w1(i).d4.edit();
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = arrayList.get(i2);
                        i2++;
                        Long l = (Long) obj6;
                        long longValue = l.longValue();
                        long Q1 = rd7.w1(i).Q1(longValue);
                        if (Q1 <= 0 && longValue > 0) {
                            Q1 = pth.j(rd7.w1(i).R2(longValue));
                        }
                        edit.putLong(qm8.n(longValue, "ask_paid_message_", "_price"), Q1);
                        nva.v(i, false).O.put(l, Long.valueOf(System.currentTimeMillis()));
                    }
                    edit.apply();
                }
                mg mgVar = new mg(i, this.b, aveVar, xjfVar, activity, arrayList, hashMap);
                if (!nva.v(i, false).e) {
                    nva v = nva.v(i, false);
                    v.e = false;
                    v.n(mgVar, false, true);
                    v.e = true;
                    break;
                } else {
                    mgVar.run();
                    break;
                }
            case 1:
                nf2 nf2Var = (nf2) obj5;
                TLObject tLObject = (TLObject) obj4;
                klb klbVar = (klb) obj3;
                mlb mlbVar = (mlb) obj2;
                String str = (String) serializable;
                int intValue = ((Integer) obj).intValue();
                boolean[] zArr = new boolean[1];
                boolean z = (tLObject instanceof TLRPC.TL_channelParticipantAdmin) || (tLObject instanceof snb);
                long j = nf2Var.Q;
                mlb mlbVar2 = nf2Var.H;
                long j2 = this.b;
                we2 we2Var = new we2(nf2Var, j2, j, klbVar, mlbVar2, mlbVar, str, intValue, zArr, j2);
                we2Var.b1 = new xe2(nf2Var, intValue, j2, this.c, z, zArr);
                nf2Var.presentFragment(we2Var);
                break;
            default:
                String str2 = LaunchActivity.I1;
                xfe xfeVar = new xfe();
                int i3 = this.c;
                xfeVar.bot = rd7.w1(i3).s1(this.b);
                xfeVar.enabled = true;
                xfeVar.write_allowed = true;
                ConnectionsManager.getInstance(i3).sendRequest(xfeVar, new bv((LaunchActivity) obj5, i3, (dk3) obj4, (e) obj3, (w8d) obj2, (String) serializable), 66);
                break;
        }
    }

    public /* synthetic */ wf(nf2 nf2Var, long j, int i, TLObject tLObject, klb klbVar, mlb mlbVar, String str, boolean z) {
        this.d = nf2Var;
        this.b = j;
        this.c = i;
        this.e = tLObject;
        this.f = klbVar;
        this.g = mlbVar;
        this.h = str;
    }

    public /* synthetic */ wf(LaunchActivity launchActivity, int i, long j, dk3 dk3Var, e eVar, w8d w8dVar, String str) {
        this.d = launchActivity;
        this.c = i;
        this.b = j;
        this.e = dk3Var;
        this.f = eVar;
        this.g = w8dVar;
        this.h = str;
    }
}
