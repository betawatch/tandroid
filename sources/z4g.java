// default package

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class z4g implements te, xj3 {
    public final /* synthetic */ d0f a;

    public /* synthetic */ z4g(d0f d0fVar) {
        this.a = d0fVar;
    }

    @Override // xj3
    public final boolean I() {
        return false;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        sja sjaVar;
        sja sjaVar2;
        int i2;
        d0f d0fVar = this.a;
        WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) d0fVar.b;
        Activity parentActivity = wallpapersListActivity.getParentActivity();
        LongSparseArray longSparseArray = wallpapersListActivity.i0;
        byte b = 3;
        bf bfVar2 = new bf(3, null, parentActivity);
        wallpapersListActivity.P = bfVar2;
        bfVar2.m0 = false;
        bfVar2.show();
        int[] iArr = {0};
        for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
            Object valueAt = longSparseArray.valueAt(i3);
            if (valueAt instanceof b5g) {
                b5g b5gVar = (b5g) valueAt;
                mbd mbdVar = b5gVar.k;
                if (mbdVar == null || mbdVar.id >= 0) {
                    valueAt = mbdVar;
                } else {
                    hg7 messagesStorage = wallpapersListActivity.getMessagesStorage();
                    messagesStorage.a.b(new jf7(messagesStorage, b5gVar.k.id, b));
                    wallpapersListActivity.f0.remove(b5gVar);
                    wallpapersListActivity.d0.remove(b5gVar.a());
                }
            }
            if (valueAt instanceof mbd) {
                iArr[0] = iArr[0] + 1;
                mbd mbdVar2 = (mbd) valueAt;
                hyd hydVar = new hyd();
                hydVar.settings = new obd();
                hydVar.unsave = true;
                if (valueAt instanceof rbd) {
                    p6c p6cVar = new p6c();
                    p6cVar.id = mbdVar2.id;
                    hydVar.wallpaper = p6cVar;
                } else {
                    o6c o6cVar = new o6c();
                    o6cVar.id = mbdVar2.id;
                    o6cVar.access_hash = mbdVar2.access_hash;
                    hydVar.wallpaper = o6cVar;
                }
                String str = mbdVar2.slug;
                if (str != null && str.equals(wallpapersListActivity.S)) {
                    wallpapersListActivity.S = eve.f1() ? "t" : "d";
                    eve.I.v(null);
                    eve.t1(true);
                }
                i2 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(hydVar, new huf(d0fVar, iArr, (byte) 4));
            }
        }
        if (iArr[0] == 0) {
            wallpapersListActivity.M0(true);
        }
        longSparseArray.clear();
        sjaVar = ((e) wallpapersListActivity).simpleActionBar;
        sjaVar.M();
        sjaVar2 = ((e) wallpapersListActivity).simpleActionBar;
        sjaVar2.y(true);
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, n6f n6fVar) {
        sja sjaVar;
        sja sjaVar2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        String b;
        WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.a.b;
        LongSparseArray longSparseArray = wallpapersListActivity.i0;
        StringBuilder sb = new StringBuilder();
        for (int i9 = 0; i9 < longSparseArray.size(); i9++) {
            Object valueAt = longSparseArray.valueAt(i9);
            if (valueAt instanceof qbd) {
                Typeface typeface = pm.a;
                qbd qbdVar = (qbd) valueAt;
                b = "https://" + rd7.w1(yhf.w0).S2 + "/bg/" + qbdVar.slug;
                StringBuilder sb2 = new StringBuilder();
                nbd nbdVar = qbdVar.settings;
                if (nbdVar != null) {
                    if (nbdVar.blur) {
                        sb2.append("blur");
                    }
                    if (qbdVar.settings.motion) {
                        if (sb2.length() > 0) {
                            sb2.append("+");
                        }
                        sb2.append("motion");
                    }
                }
                if (sb2.length() > 0) {
                    StringBuilder l = b50.l(b, "?mode=");
                    l.append(sb2.toString());
                    b = l.toString();
                }
            } else if (valueAt instanceof b5g) {
                b = ((b5g) valueAt).b();
            }
            if (!TextUtils.isEmpty(b)) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(b);
            }
        }
        longSparseArray.clear();
        sjaVar = ((e) wallpapersListActivity).simpleActionBar;
        sjaVar.M();
        sjaVar2 = ((e) wallpapersListActivity).simpleActionBar;
        sjaVar2.y(true);
        if (arrayList.size() <= 1) {
            long j = ((gg7) arrayList.get(0)).a;
            i5 = ((e) wallpapersListActivity).currentAccount;
            if (j != yhf.h(i5).e() && charSequence == null) {
                long j2 = ((gg7) arrayList.get(0)).a;
                Bundle m = sr2.m("scrollToTopOnResume", true);
                if (pth.B(j2)) {
                    m.putInt("enc_id", (int) (4294967295L & j2));
                } else {
                    if (pth.D(j2)) {
                        m.putLong("user_id", j2);
                    } else if (pth.y(j2)) {
                        m.putLong("chat_id", -j2);
                    }
                    i6 = ((e) wallpapersListActivity).currentAccount;
                    if (!rd7.w1(i6).C(m, dk3Var, null, null)) {
                        return true;
                    }
                }
                i7 = ((e) wallpapersListActivity).currentAccount;
                jq7.f(i7).k(jq7.s, new Object[0]);
                wallpapersListActivity.presentFragment(new ku1(m), true);
                i8 = ((e) wallpapersListActivity).currentAccount;
                u6a.B(i8).q0(s6a.f(sb.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                return true;
            }
        }
        wallpapersListActivity.Q0();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            long j3 = ((gg7) arrayList.get(i10)).a;
            if (charSequence != null) {
                i4 = ((e) wallpapersListActivity).currentAccount;
                u6a.B(i4).q0(s6a.f(charSequence.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            if (!TextUtils.isEmpty(sb)) {
                i3 = ((e) wallpapersListActivity).currentAccount;
                u6a.B(i3).q0(s6a.f(sb.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
        }
        dk3Var.finishFragment();
        return true;
    }

    @Override // xj3
    public final boolean w(dk3 dk3Var) {
        return false;
    }
}
