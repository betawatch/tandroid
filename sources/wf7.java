// default package

import android.app.Activity;
import android.content.Intent;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.ImportingService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
import org.telegram.ui.s;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ wf7(hg7 hg7Var, LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2, xj6 xj6Var, LongSparseIntArray longSparseIntArray3) {
        this.a = (byte) 0;
        this.b = hg7Var;
        this.c = longSparseIntArray;
        this.d = longSparseIntArray2;
        this.f = xj6Var;
        this.e = longSparseIntArray3;
    }

    private final void a() {
        nva nvaVar = (nva) this.b;
        bvb bvbVar = (bvb) this.c;
        rw4 rw4Var = (rw4) this.d;
        TLObject tLObject = (TLObject) this.e;
        b1c b1cVar = (b1c) this.f;
        if (bvbVar != null) {
            rw4Var.a(Boolean.FALSE, bvbVar.text);
            return;
        }
        m mVar = null;
        if (tLObject instanceof mqd) {
            mqd mqdVar = (mqd) tLObject;
            mqdVar.invoice.recurring = true;
            rd7.w1(nvaVar.a).o4(mqdVar.users, false);
            mVar = new m(mqdVar, b1cVar, null);
        } else if (tLObject instanceof qqd) {
            mVar = new m((qqd) tLObject);
        }
        if (mVar == null) {
            rw4Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
            return;
        }
        mVar.d1 = new mr9(rw4Var, (byte) 20);
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        if (!pm.w1(R)) {
            R.presentFragment(mVar);
            return;
        }
        th0 th0Var = new th0();
        th0Var.a = true;
        R.showAsSheet(mVar, th0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:303:0x08b3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0163  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        boolean z;
        e53 e53Var;
        long j;
        f98 f98Var;
        u9b u9bVar;
        int i3;
        qf8 qf8Var;
        String str;
        ave aveVar;
        Object[] objArr;
        int size;
        psb psbVar = null;
        m mVar = null;
        byte b = 1;
        switch (this.a) {
            case 0:
                ((hg7) this.b).b2(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (xj6) this.f, (LongSparseIntArray) this.e);
                break;
            case 1:
                xm7 xm7Var = (xm7) this.b;
                kid kidVar = (kid) this.c;
                czb czbVar = (czb) this.d;
                bvb bvbVar = (bvb) this.e;
                n5e n5eVar = (n5e) this.f;
                e eVar = xm7Var.E1;
                xm7Var.z1 = false;
                if (kidVar != null) {
                    if (kidVar.users.isEmpty()) {
                        if (eVar.getParentActivity() != null) {
                            pm.Y3(xm7Var.P1, true, 0.5f, true, true);
                            pm.Y3(xm7Var.Q1, false, 0.5f, true, true);
                            sk.u(eVar, czbVar.first_name, czbVar.last_name, czbVar.phone);
                            break;
                        }
                    } else {
                        rd7.w1(xm7Var.a).o4(kidVar.users, false);
                        rd7.w1(xm7Var.a).N3(kidVar.users.get(0), null, eVar, 1);
                        xm7Var.dismiss();
                        break;
                    }
                } else {
                    pm.Y3(xm7Var.P1, true, 0.5f, true, true);
                    pm.Y3(xm7Var.Q1, false, 0.5f, true, true);
                    sk.c0(xm7Var.a, bvbVar, eVar, n5eVar, new Object[0]);
                    break;
                }
                break;
            case 2:
                ((is7) this.b).F((ArrayList) this.c, (xj6) this.f, (ArrayList) this.d, (Collection) this.e);
                break;
            case 3:
                kn5 kn5Var = (kn5) this.b;
                bvb bvbVar2 = (bvb) this.c;
                xp7 xp7Var = (xp7) this.d;
                u38 u38Var = (u38) this.e;
                uzd uzdVar = (uzd) this.f;
                i48 i48Var = (i48) kn5Var.b;
                if (bvbVar2 == null) {
                    i48Var.F1.p(i48Var.I, (String) i48Var.w1.get("email"), null, null, null, null, null, null, null, null, xp7Var, u38Var);
                    break;
                } else {
                    i = ((e) i48Var).currentAccount;
                    sk.c0(i, bvbVar2, i48Var, uzdVar, new Object[0]);
                    u38Var.R(null, null);
                    break;
                }
            case 4:
                e48 e48Var = (e48) this.b;
                bvb bvbVar3 = (bvb) this.c;
                Bundle bundle = (Bundle) this.d;
                TLObject tLObject = (TLObject) this.e;
                y0e y0eVar = (y0e) this.f;
                e48Var.N = false;
                i48 i48Var2 = e48Var.U;
                if (bvbVar3 == null) {
                    i48Var2.m1(bundle, (dhd) tLObject, true);
                } else {
                    i2 = ((e) i48Var2).currentAccount;
                    bf bfVar = (bf) sk.c0(i2, bvbVar3, i48Var2, y0eVar, new Object[0]);
                    if (bfVar != null && bvbVar3.text.contains("PHONE_CODE_EXPIRED")) {
                        bfVar.q0 = new a48(e48Var, b);
                    }
                }
                i48Var2.I1();
                break;
            case 5:
                ((m) this.b).v0((bvb) this.c, (TLObject) this.d, (String) this.e, (ywd) this.f);
                break;
            case 6:
                fh3 fh3Var = (fh3) this.b;
                gh3 gh3Var = (gh3) this.c;
                Long l = (Long) this.d;
                e9b e9bVar = (e9b) this.e;
                Runnable runnable = (Runnable) this.f;
                if (fh3Var == null) {
                    fh3Var = gh3Var.e(l.longValue());
                }
                e9bVar.Y(a9b.c(fh3Var));
                runnable.run();
                break;
            case 7:
                f98 f98Var2 = (f98) this.b;
                l3b l3bVar = (l3b) this.c;
                bvb bvbVar4 = (bvb) this.d;
                i0d i0dVar = (i0d) this.e;
                h7b h7bVar = (h7b) this.f;
                m88 m88Var = f98Var2.G0;
                e53 e53Var2 = f98Var2.f0;
                if (l3bVar != null) {
                    l3bVar.run();
                }
                if (bvbVar4 == null || "STORY_NOT_MODIFIED".equals(bvbVar4.text)) {
                    i0dVar.parsedPrivacy = h7bVar;
                    ArrayList arrayList = h7bVar.b;
                    int i4 = h7bVar.a;
                    ArrayList arrayList2 = h7bVar.c;
                    ArrayList<hpc> arrayList3 = new ArrayList<>();
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        j3c j3cVar = (j3c) arrayList.get(i5);
                        if (j3cVar instanceof k3c) {
                            arrayList3.add(new ipc());
                        } else if (j3cVar instanceof n3c) {
                            arrayList3.add(new lpc());
                        } else if (j3cVar instanceof o3c) {
                            arrayList3.add(new mpc());
                        } else {
                            if (j3cVar instanceof r3c) {
                                r3c r3cVar = (r3c) j3cVar;
                                tpc tpcVar = new tpc();
                                int i6 = 0;
                                while (i6 < r3cVar.users.size()) {
                                    i6 = zlg.f(i6, 1, r3cVar.users.get(i6).user_id, tpcVar.users);
                                    r3cVar = r3cVar;
                                    e53Var2 = e53Var2;
                                }
                                e53Var = e53Var2;
                                arrayList3.add(tpcVar);
                            } else {
                                e53Var = e53Var2;
                                if (j3cVar instanceof p3c) {
                                    p3c p3cVar = (p3c) j3cVar;
                                    opc opcVar = new opc();
                                    for (int i7 = 0; i7 < p3cVar.users.size(); i7 = zlg.f(i7, 1, p3cVar.users.get(i7).user_id, opcVar.users)) {
                                    }
                                    arrayList3.add(opcVar);
                                }
                            }
                            i5++;
                            e53Var2 = e53Var;
                        }
                        e53Var = e53Var2;
                        i5++;
                        e53Var2 = e53Var;
                    }
                    e53 e53Var3 = e53Var2;
                    i0dVar.privacy = arrayList3;
                    i0dVar.close_friends = i4 == 1;
                    i0dVar.contacts = i4 == 2;
                    i0dVar.selected_contacts = i4 == 3;
                    rd7.w1(f98Var2.g2).S1().s0(i0dVar.dialogId, i0dVar, true);
                    f98Var2.F3 = true;
                    if (i4 == 4) {
                        new d41(m88Var, e53Var3).Q(R.raw.contact_check, 36, md6.N0("StorySharedToEveryone")).j();
                    } else if (i4 == 1) {
                        new d41(m88Var, e53Var3).Q(R.raw.contact_check, 36, md6.N0("StorySharedToCloseFriends")).j();
                    } else if (i4 == 2) {
                        if (arrayList2.isEmpty()) {
                            new d41(m88Var, e53Var3).Q(R.raw.contact_check, 36, md6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new d41(m88Var, e53Var3).Q(R.raw.contact_check, 36, md6.G(arrayList2.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i4 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList2);
                        Iterator it = h7bVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        d41 d41Var = new d41(m88Var, e53Var3);
                        int size2 = hashSet.size();
                        z = false;
                        d41Var.Q(R.raw.contact_check, 36, md6.G(size2, "StorySharedToContacts", new Object[0])).j();
                    }
                    z = false;
                } else {
                    sr2.u(null, 2131743230, new d41(m88Var, e53Var2), R.raw.error, 36);
                    z = false;
                }
                f98Var2.W0(z);
                break;
            case 8:
                a98 a98Var = (a98) this.b;
                Activity activity = (Activity) this.c;
                i0d i0dVar2 = (i0d) this.d;
                v9b v9bVar = (v9b) this.e;
                d98 d98Var = (d98) this.f;
                e9b D = e9b.D(activity, a98Var.x.g2);
                x40 x40Var = a98Var.x.q2;
                long j2 = (x40Var == null || (u9bVar = (u9b) x40Var.c) == null) ? 0L : u9bVar.currentPosition;
                s5b n = s5b.n(a98Var.x.s1.f(), a98Var.x.s1.a);
                f98 f98Var3 = a98Var.x;
                n.e = f98Var3.f1;
                i0d i0dVar3 = f98Var3.s1.a;
                if (i0dVar3 != null && kdi.a(i0dVar3) != null && kdi.a(i0dVar3).document != null) {
                    dsb dsbVar = kdi.a(i0dVar3).document;
                    int i8 = 0;
                    while (true) {
                        if (i8 < dsbVar.attributes.size()) {
                            if (dsbVar.attributes.get(i8) instanceof psb) {
                                psbVar = (psb) dsbVar.attributes.get(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    if (psbVar != null) {
                        j = (long) (psbVar.video_start_ts * 1000.0d);
                        n.e0 = j;
                        s5b g = n.g();
                        g.b0 = true;
                        g.c0 = kdi.a(a98Var.x.s1.a).document;
                        f98Var = a98Var.x;
                        g.d0 = new rq6((Object) a98Var, (Object) f98Var.s1.a, (Object) i0dVar2, (byte) 6);
                        if (f98Var.u0()) {
                            f98 f98Var4 = a98Var.x;
                            g.J0 = f98Var4.f1;
                            g.L0 = rd7.s5(kdi.a(f98Var4.s1.a));
                            g3b g3bVar = v9bVar.R0;
                            if (g3bVar instanceof a3b) {
                                g.K0 = ((a3b) g3bVar).E;
                            }
                        }
                        D.S(a9b.d(v9bVar), g, j2);
                        D.U = new r88(a98Var, b);
                        D.V = new s88(a98Var, d98Var, null == true ? 1 : 0);
                        break;
                    }
                }
                j = 0;
                n.e0 = j;
                s5b g2 = n.g();
                g2.b0 = true;
                g2.c0 = kdi.a(a98Var.x.s1.a).document;
                f98Var = a98Var.x;
                g2.d0 = new rq6((Object) a98Var, (Object) f98Var.s1.a, (Object) i0dVar2, (byte) 6);
                if (f98Var.u0()) {
                }
                D.S(a9b.d(v9bVar), g2, j2);
                D.U = new r88(a98Var, b);
                D.V = new s88(a98Var, d98Var, null == true ? 1 : 0);
                break;
            case 9:
                s sVar = (s) this.b;
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.c;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                qf8 qf8Var2 = (qf8) this.f;
                PhotoViewer photoViewer = sVar.r;
                photoViewer.r4 = null;
                mf8 mf8Var = photoViewer.i0;
                if (mf8Var != null && photoViewer.k0 != null) {
                    mf8Var.setLayerType(0, null);
                    photoViewer.p4 = (byte) 0;
                    photoViewer.I0();
                    photoViewer.q4 = 0L;
                    photoViewer.K1 = null;
                    photoViewer.I1.a = false;
                    photoViewer.L1 = null;
                    photoViewer.J1.a = false;
                    photoViewer.N1();
                    photoViewer.J1();
                    photoViewer.i0.invalidate();
                    for (ClippingImageView clippingImageView : clippingImageViewArr) {
                        clippingImageView.setVisibility(8);
                    }
                    rf8 rf8Var = photoViewer.s4;
                    if (rf8Var != null) {
                        rf8Var.a.t0(true, true);
                    }
                    rf8 rf8Var2 = photoViewer.t4;
                    if (rf8Var2 != null && !rf8Var2.s) {
                        rf8Var2.a.t0(false, true);
                    }
                    if (list != null && (i3 = photoViewer.g2) != 3 && i3 != 1 && ((qf8Var = photoViewer.d) == null || !qf8Var.P())) {
                        photoViewer.X0();
                    }
                    aof aofVar = photoViewer.J2;
                    if (aofVar != null && aofVar.c0() && photoViewer.v1 && !photoViewer.j7.isEmpty()) {
                        photoViewer.C1(photoViewer.J2.S());
                        photoViewer.r1(true);
                    }
                    if (photoViewer.v4) {
                        photoViewer.H0(num.intValue());
                    }
                    if (qf8Var2 != null) {
                        qf8Var2.e();
                        break;
                    }
                }
                break;
            case 10:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                bvb bvbVar5 = (bvb) this.c;
                boolean[] zArr = (boolean[]) this.d;
                iwb iwbVar = (iwb) this.e;
                qyd qydVar = (qyd) this.f;
                if (bvbVar5 != null) {
                    privacyControlActivity.T0();
                    break;
                } else {
                    zArr[1] = true;
                    if (iwbVar != null) {
                        iwb iwbVar2 = qydVar.settings;
                        iwbVar.new_noncontact_peers_require_premium = iwbVar2.new_noncontact_peers_require_premium;
                        int i9 = iwbVar2.flags;
                        iwbVar.flags = i9;
                        iwbVar.disallowed_stargifts = iwbVar2.disallowed_stargifts;
                        long j3 = iwbVar2.noncontact_peers_paid_stars;
                        if (j3 > 0) {
                            iwbVar.flags = i9 | 32;
                            iwbVar.noncontact_peers_paid_stars = j3;
                        } else {
                            iwbVar.flags = i9 & (-33);
                            iwbVar.noncontact_peers_paid_stars = 0L;
                        }
                    }
                    if (zArr[0]) {
                        privacyControlActivity.J0();
                    }
                    privacyControlActivity.getNotificationCenter().k(50, new Object[0]);
                    break;
                }
            case 11:
                qp8 qp8Var = (qp8) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                x8d x8dVar = (x8d) this.d;
                wfb wfbVar = (wfb) this.e;
                bvb bvbVar6 = (bvb) this.f;
                PrivacyControlActivity privacyControlActivity2 = qp8Var.d;
                if (dja.b(xfb.b, tLObject2)) {
                    w31 Q = d41.b0(privacyControlActivity2).Q(R.raw.contact_check, 36, md6.M0(2131746389, null));
                    Q.j = 5000;
                    Q.j();
                    break;
                } else {
                    if (x8dVar != null) {
                        int i10 = x8dVar.flags2;
                        if (wfbVar == null) {
                            x8dVar.flags2 = i10 & (-33);
                        } else {
                            x8dVar.flags2 = i10 | 32;
                        }
                        x8dVar.birthday = wfbVar;
                        privacyControlActivity2.getMessagesStorage().r2(x8dVar, false);
                    }
                    if (bvbVar6 != null && (str = bvbVar6.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        if (privacyControlActivity2.getParentActivity() != null) {
                            Activity parentActivity = privacyControlActivity2.getParentActivity();
                            aveVar = ((e) privacyControlActivity2).resourceProvider;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, parentActivity);
                            alertDialog$Builder.a.V = md6.M0(2131746385, null);
                            alertDialog$Builder.a.X = md6.M0(2131746386, null);
                            alertDialog$Builder.j(md6.M0(2131747363, null), null);
                            privacyControlActivity2.showDialog(alertDialog$Builder.a);
                            break;
                        }
                    } else {
                        sr2.u(null, 2131743230, d41.b0(privacyControlActivity2), R.raw.error, 36);
                        break;
                    }
                }
                break;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                qnb qnbVar = (qnb) this.d;
                w8d w8dVar = (w8d) this.e;
                er8 er8Var = (er8) this.f;
                RectF rectF = ProfileActivity.o7;
                if (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(qnbVar instanceof snb)) {
                    er8Var.a(1);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                    alertDialog$Builder2.a.V = md6.M0(R.string.AppName, null);
                    alertDialog$Builder2.a.X = md6.a0(null, null, 2131754343, wu2.m(0, w8dVar.first_name, w8dVar.last_name));
                    alertDialog$Builder2.j(md6.M0(2131747363, null), new ws7(er8Var, (byte) 28));
                    alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                    profileActivity.showDialog(alertDialog$Builder2.a);
                    break;
                }
                break;
            case 13:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str2 = (String) this.d;
                w8d w8dVar2 = (w8d) this.e;
                bvb bvbVar7 = (bvb) this.f;
                RectF rectF2 = ProfileActivity.o7;
                if (tLObject3 instanceof kjd) {
                    eng.a(profileActivity2.getParentActivity(), 1, str2, w8dVar2, (kjd) tLObject3, profileActivity2.D0);
                    break;
                } else {
                    d41.c0(bvbVar7);
                    break;
                }
            case 14:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                wad wadVar = (wad) this.d;
                v vVar = (v) this.e;
                bvb bvbVar8 = (bvb) this.f;
                RectF rectF3 = ProfileActivity.o7;
                if (tLObject4 instanceof kjd) {
                    kjd kjdVar = (kjd) tLObject4;
                    if (profileActivity3.h1 != 0) {
                        profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1));
                    } else {
                        profileActivity3.getMessagesController().O0(Long.valueOf(profileActivity3.i1));
                    }
                    String str3 = "@" + wadVar.username;
                    String format = md6.D0().n0().format(new Date(kjdVar.purchase_date * 1000));
                    String e = vj0.h().e(kjdVar.crypto_amount, kjdVar.crypto_currency);
                    String e2 = vj0.h().e(kjdVar.amount, kjdVar.currency);
                    w31 w = new d41(vVar.v1, profileActivity3.D0).w(R.drawable.filled_username, pm.d4(pm.X2(md6.a0(null, null, 2131750438, str3, format, e, TextUtils.isEmpty(e2) ? "" : tm6.p("(", e2, ")"))), new xo8(profileActivity3, kjdVar, (byte) 12)));
                    iv5 iv5Var = new iv5(profileActivity3, kjdVar, (byte) 29);
                    c31 c31Var = w.e;
                    if (c31Var != null) {
                        c31Var.setOnClickListener(iv5Var);
                    }
                    w.k(false);
                    break;
                } else {
                    d41.c0(bvbVar8);
                    break;
                }
            case 15:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                x8d x8dVar2 = (x8d) this.d;
                wfb wfbVar2 = (wfb) this.e;
                bvb bvbVar9 = (bvb) this.f;
                RectF rectF4 = ProfileActivity.o7;
                profileActivity4.Z2(tLObject5, x8dVar2, wfbVar2, bvbVar9);
                break;
            case 16:
                au8 au8Var = (au8) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                e eVar2 = au8Var.e;
                if (str4.equals(au8Var.H)) {
                    if (!au8Var.x && (eVar2 instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar2).S.b.getImageReceiver().u0(false);
                            ((ProfileActivity) eVar2).S.d.setText(md6.M0(2131744999, null));
                        } catch (Exception e3) {
                            xc4.g(e3, true);
                        }
                    }
                    au8Var.x = true;
                    au8Var.r = arrayList4;
                    au8Var.s = arrayList5;
                    au8Var.n = arrayList6;
                    au8Var.f();
                    if (eVar2 instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar2).S.b.getImageReceiver().u0(false);
                            break;
                        } catch (Exception e4) {
                            xc4.g(e4, true);
                            return;
                        }
                    }
                }
                break;
            case 17:
                p29 p29Var = (p29) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                o29 o29Var = (o29) this.e;
                n57 n57Var = (n57) this.f;
                int i11 = p29Var.a;
                rd7.w1(i11).o4(arrayList7, true);
                rd7.w1(i11).h4(arrayList8, true);
                o29Var.e = n57Var;
                if (n57Var != null) {
                    n57Var.l(o29Var.a, o29Var.b);
                }
                p29Var.l();
                jq7.f(i11).k(jq7.H1, new Object[0]);
                break;
            case 18:
                p29 p29Var2 = (p29) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                ArrayList<Integer> arrayList9 = (ArrayList) this.d;
                gfe gfeVar = (gfe) this.e;
                bvb bvbVar10 = (bvb) this.f;
                if (tLObject6 instanceof wnd) {
                    ArrayList<a9c> arrayList10 = ((wnd) tLObject6).messages;
                    arrayList9.clear();
                    int size3 = arrayList10.size();
                    int i12 = 0;
                    while (i12 < size3) {
                        a9c a9cVar = arrayList10.get(i12);
                        i12++;
                        arrayList9.add(Integer.valueOf(a9cVar.id));
                    }
                    gfeVar.id = arrayList9;
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        gfeVar.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(p29Var2.a).sendRequest(gfeVar, null);
                    break;
                } else {
                    xc4.d("received " + tLObject6 + " " + bvbVar10 + " on getQuickReplyMessages when trying to send quick reply");
                    break;
                }
            case 19:
                p29 p29Var3 = (p29) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                ArrayList arrayList13 = (ArrayList) this.e;
                Runnable runnable2 = (Runnable) this.f;
                p29Var3.e = false;
                int i14 = p29Var3.a;
                rd7.w1(i14).o4(arrayList11, true);
                rd7.w1(i14).h4(arrayList12, true);
                ArrayList arrayList14 = p29Var3.b;
                arrayList14.clear();
                arrayList14.addAll(arrayList13);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    p29Var3.i(null, false);
                }
                jq7.f(i14).k(jq7.H1, new Object[0]);
                break;
            case 20:
                ((d1a) this.b).n((View) this.c, Long.valueOf(((pn) this.d).documentId), (dsb) this.e, ((n0a) this.f).s, null);
                break;
            case 21:
                m1a m1aVar = (m1a) this.b;
                bvb bvbVar11 = (bvb) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                w8d w8dVar3 = (w8d) this.f;
                if (bvbVar11 == null) {
                    oed oedVar = (oed) tLObject7;
                    twoStepVerificationActivity.H = oedVar;
                    TwoStepVerificationActivity.l0(oedVar);
                    m1aVar.U0(w8dVar3, twoStepVerificationActivity.k0(), twoStepVerificationActivity);
                    break;
                }
                break;
            case 22:
                lq8 lq8Var = (lq8) this.b;
                w8d w8dVar4 = (w8d) this.c;
                String str5 = (String) this.d;
                p49 p49Var = (p49) this.e;
                x0d x0dVar = (x0d) this.f;
                ArrayList arrayList15 = new ArrayList();
                arrayList15.add(w8dVar4);
                i3a i3aVar = (i3a) lq8Var.c;
                wu2.r(i3aVar.w).i(arrayList15, false);
                new d41(i3aVar, i3aVar.s).Q(R.raw.ic_ban, 36, md6.a0(null, null, 2131751389, str5)).j();
                p49Var.a(true, i3aVar.b(x0dVar) ? 1.0f : 0.5f);
                break;
            case 23:
                h4a h4aVar = (h4a) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                t5c t5cVar = (t5c) this.d;
                bvb bvbVar12 = (bvb) this.e;
                xge xgeVar = (xge) this.f;
                int i15 = h4aVar.S1;
                e eVar3 = h4aVar.q1;
                if (dja.b(xfb.b, tLObject8)) {
                    vj0 h = vj0.h();
                    Activity parentActivity2 = eVar3.getParentActivity();
                    l5 a = l5.a(i15);
                    yg2 yg2Var = new yg2((byte) 8, false);
                    yg2Var.f0(h4aVar.Y1.g);
                    h.k(parentActivity2, a, t5cVar, Collections.singletonList(yg2Var.e()));
                    break;
                } else if (bvbVar12 != null) {
                    sk.c0(i15, bvbVar12, eVar3, xgeVar, new Object[0]);
                    break;
                }
                break;
            case 24:
                u6a u6aVar = (u6a) this.b;
                File file = (File) this.c;
                pm.h3(new ct9(u6aVar, u6aVar.z(file.toString(), null, false), (n57) this.d, file, (k6a) this.e, (String) this.f, (byte) 5));
                break;
            case 25:
                u6a u6aVar2 = (u6a) this.b;
                p6a p6aVar = (p6a) this.c;
                HashMap hashMap = (HashMap) this.d;
                String str6 = (String) this.e;
                x1b x1bVar = (x1b) this.f;
                if (((o6a) p6aVar.d.get(0)).f != null) {
                    p6aVar.b();
                } else {
                    u6aVar2.I.putAll(hashMap);
                    u6aVar2.J.put(str6, p6aVar);
                    u6a u6aVar3 = p6aVar.o;
                    u6aVar3.getNotificationCenter().k(jq7.y1, p6aVar.e);
                    p6aVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList16 = p6aVar.d;
                    int size4 = arrayList16.size();
                    for (int i16 = 0; i16 < size4; i16++) {
                        u6aVar3.getFileLoader().k0(false, 67108864, ((o6a) arrayList16.get(i16)).a, true);
                    }
                    u6aVar2.getNotificationCenter().k(jq7.x1, str6);
                    x1bVar.a(str6);
                }
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    break;
                } catch (Throwable th) {
                    xc4.g(th, true);
                    return;
                }
            case 26:
                u6a u6aVar4 = (u6a) this.b;
                k6a k6aVar = (k6a) this.c;
                File file2 = (File) this.d;
                dsb dsbVar2 = (dsb) this.e;
                n57 n57Var2 = (n57) this.f;
                k6aVar.l = null;
                k6aVar.m.k.attachPath = file2.toString();
                if (!dsbVar2.thumbs.isEmpty()) {
                    qnc qncVar = dsbVar2.thumbs.get(0);
                    if (!(qncVar instanceof znc)) {
                        k6aVar.g = qncVar;
                        k6aVar.h = dsbVar2;
                    }
                }
                ArrayList arrayList17 = new ArrayList();
                arrayList17.add(n57Var2.k);
                u6aVar4.getMessagesStorage().p1(arrayList17, false, true, false, 0, false, n57Var2.r1 ? 1 : 0, 0L);
                k6aVar.p = true;
                u6aVar4.L(k6aVar, -1);
                u6aVar4.getNotificationCenter().k(51, k6aVar.m.k);
                break;
            case 27:
                nja njaVar = (nja) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                bvb bvbVar13 = (bvb) this.d;
                HashSet hashSet2 = (HashSet) this.e;
                y9a y9aVar = (y9a) this.f;
                ArrayList arrayList18 = njaVar.c;
                njaVar.f = false;
                int i17 = njaVar.a;
                int currentTime = ConnectionsManager.getInstance(i17).getCurrentTime();
                if (!(tLObject9 instanceof k8d)) {
                    if (bvbVar13 != null) {
                        njaVar.g("upload error " + bvbVar13.text);
                        String str7 = bvbVar13.text;
                        if (str7 != null && str7.startsWith("FLOOD_WAIT_")) {
                            njaVar.e = Math.max(60, Utilities.A(bvbVar13.text).intValue()) + currentTime;
                        } else if (!"SIM_BIND_DIAGNOSTICS_INVALID".equals(bvbVar13.text)) {
                            njaVar.d = currentTime + 60;
                        }
                    }
                    objArr = false;
                    if (objArr != false && !njaVar.g) {
                        njaVar.h = false;
                        for (size = arrayList18.size() - 1; size >= 0; size--) {
                            if (hashSet2.contains(((mja) arrayList18.get(size)).b.event_id)) {
                                arrayList18.remove(size);
                            } else {
                                String str8 = ((mja) arrayList18.get(size)).b.trigger;
                                if (!"foreground".equals(str8) && !"resume".equals(str8) && !"background".equals(str8)) {
                                    njaVar.h = true;
                                }
                            }
                        }
                        njaVar.j();
                    }
                    if (y9aVar == null) {
                        y9aVar.run();
                        break;
                    } else if (objArr != false) {
                        njaVar.l();
                        break;
                    }
                } else {
                    njaVar.d = 0;
                    rd7.w1(i17).d4((k8d) tLObject9, false);
                }
                objArr = true;
                if (objArr != false) {
                    njaVar.h = false;
                    while (size >= 0) {
                    }
                    njaVar.j();
                }
                if (y9aVar == null) {
                }
                break;
            case 28:
                a();
                break;
            default:
                nva nvaVar = (nva) this.b;
                bvb bvbVar14 = (bvb) this.c;
                de2 de2Var = (de2) this.d;
                TLObject tLObject10 = (TLObject) this.e;
                b1c b1cVar = (b1c) this.f;
                if (bvbVar14 != null) {
                    de2Var.a(Boolean.FALSE, bvbVar14.text);
                    break;
                } else {
                    if (tLObject10 instanceof mqd) {
                        mqd mqdVar = (mqd) tLObject10;
                        mqdVar.invoice.recurring = true;
                        rd7.w1(nvaVar.a).o4(mqdVar.users, false);
                        mVar = new m(mqdVar, b1cVar, null);
                    } else if (tLObject10 instanceof qqd) {
                        mVar = new m((qqd) tLObject10);
                    }
                    if (mVar != null) {
                        mVar.d1 = new mr9(de2Var, (byte) 21);
                        e R = LaunchActivity.R();
                        if (R != null) {
                            if (pm.w1(R)) {
                                th0 th0Var = new th0();
                                th0Var.a = true;
                                R.showAsSheet(mVar, th0Var);
                                break;
                            } else {
                                R.presentFragment(mVar);
                                break;
                            }
                        }
                    } else {
                        de2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ wf7(is7 is7Var, ArrayList arrayList, xj6 xj6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 2;
        this.b = is7Var;
        this.c = arrayList;
        this.f = xj6Var;
        this.d = arrayList2;
        this.e = collection;
    }

    public /* synthetic */ wf7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
