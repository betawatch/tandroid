// default package

import android.text.TextUtils;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class vda {
    public int a;
    public final TL_stories.StoryItem b;
    public final long c;
    public final int d;
    public boolean e;
    public final boolean f;
    public final boolean j;
    public final boolean k;
    public boolean l;
    public String n;
    public final boolean q;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public boolean m = true;
    public int o = -1;
    public final HashSet p = new HashSet();
    public final ArrayList r = new ArrayList();
    public final kda s = new kda();

    public vda(int i, long j, TL_stories.StoryItem storyItem) {
        vuc vucVar;
        this.d = i;
        this.b = storyItem;
        this.f = j < 0;
        this.c = j;
        vuc vucVar2 = storyItem.views;
        int i2 = vucVar2 == null ? 0 : vucVar2.views_count;
        this.a = i2;
        if (i2 < 200) {
            this.q = true;
        }
        boolean z = mgb.v(storyItem) && !t9f.h(i).p();
        this.j = z;
        if (z && (vucVar = storyItem.views) != null && vucVar.reactions_count > 0) {
            this.j = false;
            this.k = true;
            z = false;
        }
        if (z) {
            return;
        }
        this.l = true;
        if (storyItem.views != null) {
            for (int i3 = 0; i3 < storyItem.views.recent_viewers.size(); i3++) {
                Long l = storyItem.views.recent_viewers.get(i3);
                long longValue = l.longValue();
                if (mk7.w1(i).b2(l) != null) {
                    suc sucVar = new suc();
                    sucVar.user_id = longValue;
                    sucVar.date = 0;
                    this.g.add(sucVar);
                }
            }
        }
    }

    public final void a() {
        String str;
        String str2;
        String str3;
        String str4;
        if (this.f) {
            return;
        }
        ArrayList arrayList = this.g;
        arrayList.clear();
        kda kdaVar = this.s;
        boolean z = kdaVar.b;
        ArrayList arrayList2 = this.h;
        if (z || !TextUtils.isEmpty(kdaVar.c)) {
            if (TextUtils.isEmpty(kdaVar.c)) {
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
            } else {
                str = kdaVar.c.trim().toLowerCase();
                str2 = fj6.D0().S0(str, true, false);
                str4 = h50.i(" ", str);
                str3 = h50.i(" ", str2);
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                k2d b2 = mk7.w1(this.d).b2(Long.valueOf(((ruc) arrayList2.get(i)).user_id));
                boolean z2 = !kdaVar.b || (b2 != null && b2.contact);
                if (z2 && str != null) {
                    String lowerCase = jx2.m(0, b2.first_name, b2.last_name).toLowerCase();
                    String p = faf.p(b2);
                    String N3 = nm.N3(lowerCase);
                    if ((lowerCase == null || (!lowerCase.startsWith(str) && !lowerCase.contains(str4))) && !N3.startsWith(str2) && !N3.contains(str3) && (p == null || (!p.startsWith(str2) && !p.contains(str3)))) {
                        z2 = false;
                    }
                }
                if (z2) {
                    arrayList.add((ruc) arrayList2.get(i));
                }
            }
        } else {
            arrayList.addAll(arrayList2);
        }
        if (kdaVar.a) {
            return;
        }
        Collections.sort(arrayList, Comparator$-CC.comparingInt(new tn((byte) 13)));
    }

    public final int b() {
        return (this.f ? this.i : this.g).size();
    }

    public final void c() {
        if (this.e || !this.m || this.j) {
            return;
        }
        boolean z = this.f;
        long j = this.c;
        final byte b = 0;
        int i = this.d;
        TL_stories.StoryItem storyItem = this.b;
        kda kdaVar = this.s;
        final byte b2 = 1;
        if (z) {
            mde mdeVar = new mde();
            mdeVar.forwards_first = kdaVar.a;
            mdeVar.id = storyItem.id;
            mdeVar.peer = mk7.w1(i).n1(j);
            mdeVar.limit = (this.l || this.i.size() < 20) ? 20 : 100;
            mdeVar.offset = this.n;
            this.e = true;
            ug4.b("SelfStoryViewsPage reactions load next " + storyItem.id + " " + this.l + " offset=" + mdeVar.offset);
            int sendRequest = ConnectionsManager.getInstance(i).sendRequest(mdeVar, new RequestDelegate(this) { // from class: tda
                public final /* synthetic */ vda b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b) {
                        case 0:
                            final byte b3 = 1;
                            final vda vdaVar = this.b;
                            final int[] iArr = r2;
                            nm.h3(new Runnable() { // from class: uda
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i2;
                                    TL_stories.StoryItem storyItem2;
                                    boolean z2;
                                    boolean z3;
                                    boolean z4;
                                    byte b4 = b3;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    TLObject tLObject2 = tLObject;
                                    int[] iArr2 = iArr;
                                    vda vdaVar2 = vdaVar;
                                    switch (b4) {
                                        case 0:
                                            ArrayList arrayList = vdaVar2.r;
                                            ArrayList arrayList2 = vdaVar2.h;
                                            int i3 = vdaVar2.d;
                                            TL_stories.StoryItem storyItem3 = vdaVar2.b;
                                            ArrayList arrayList3 = vdaVar2.g;
                                            if (iArr2[0] != vdaVar2.o) {
                                                ug4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                break;
                                            } else {
                                                vdaVar2.e = false;
                                                vdaVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    rkd rkdVar = (rkd) tLObject2;
                                                    sp6 sp6Var = mk7.w1(i3).S1().M;
                                                    if (rkdVar.views != null) {
                                                        int i4 = 0;
                                                        while (i4 < rkdVar.views.size()) {
                                                            ruc rucVar = rkdVar.views.get(i4);
                                                            TL_stories.StoryItem storyItem4 = storyItem3;
                                                            if (sp6Var.d(rucVar.user_id)) {
                                                                sp6Var.k(rucVar.user_id, Boolean.valueOf(rucVar.blocked_my_stories_from));
                                                            }
                                                            i4++;
                                                            storyItem3 = storyItem4;
                                                        }
                                                    }
                                                    storyItem2 = storyItem3;
                                                    mk7.w1(i3).o4(rkdVar.users, false);
                                                    mk7.w1(i3).h4(rkdVar.chats, false);
                                                    cn7.c0(i3).s1(rkdVar.users, rkdVar.chats, true, false);
                                                    if (vdaVar2.l) {
                                                        vdaVar2.l = false;
                                                        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                            vdaVar2.p.add(Long.valueOf(((ruc) arrayList3.get(i5)).user_id));
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2.clear();
                                                    }
                                                    boolean z5 = vdaVar2.q;
                                                    ArrayList<ruc> arrayList4 = rkdVar.views;
                                                    if (z5) {
                                                        arrayList2.addAll(arrayList4);
                                                        vdaVar2.a();
                                                    } else {
                                                        arrayList3.addAll(arrayList4);
                                                    }
                                                    if (rkdVar.views.isEmpty()) {
                                                        z2 = false;
                                                        vdaVar2.m = false;
                                                    } else {
                                                        vdaVar2.m = true;
                                                        z2 = false;
                                                    }
                                                    String str = rkdVar.next_offset;
                                                    vdaVar2.n = str;
                                                    if (TextUtils.isEmpty(str)) {
                                                        vdaVar2.m = z2;
                                                    }
                                                    vuc vucVar = storyItem2.views;
                                                    if (vucVar == null) {
                                                        vucVar = new wuc();
                                                        storyItem2.views = vucVar;
                                                    }
                                                    if (rkdVar.count > vucVar.views_count) {
                                                        vucVar.recent_viewers.clear();
                                                        int i6 = 0;
                                                        while (true) {
                                                            int min = Math.min(3, rkdVar.users.size());
                                                            vuc vucVar2 = storyItem2.views;
                                                            if (i6 < min) {
                                                                i6 = zkg.f(i6, 1, rkdVar.users.get(i6).id, vucVar2.recent_viewers);
                                                            } else {
                                                                z3 = true;
                                                                vucVar2.views_count = rkdVar.count;
                                                                vucVar = vucVar2;
                                                                z4 = true;
                                                            }
                                                        }
                                                    } else {
                                                        z3 = true;
                                                        z4 = false;
                                                    }
                                                    int i7 = vucVar.reactions_count;
                                                    int i8 = rkdVar.reactions_count;
                                                    if (i7 != i8) {
                                                        vucVar.reactions_count = i8;
                                                    } else {
                                                        z3 = z4;
                                                    }
                                                    if (z3) {
                                                        i2 = 0;
                                                        ex7.f(i3).k(ex7.E5, new Object[0]);
                                                    } else {
                                                        i2 = 0;
                                                    }
                                                } else {
                                                    i2 = 0;
                                                    storyItem2 = storyItem3;
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        vdaVar2.a = 0;
                                                    }
                                                    vdaVar2.m = false;
                                                }
                                                ug4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + vdaVar2.m);
                                                for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                    ((wda) arrayList.get(i9)).c(vdaVar2);
                                                }
                                                if (arrayList3.size() < 20 && vdaVar2.m) {
                                                    vdaVar2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = vdaVar2.r;
                                            TL_stories.StoryItem storyItem5 = vdaVar2.b;
                                            int i10 = vdaVar2.d;
                                            ArrayList arrayList6 = vdaVar2.i;
                                            if (iArr2[0] != vdaVar2.o) {
                                                ug4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                break;
                                            } else {
                                                vdaVar2.e = false;
                                                vdaVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    pkd pkdVar = (pkd) tLObject2;
                                                    mk7.w1(i10).o4(pkdVar.users, false);
                                                    mk7.w1(i10).h4(pkdVar.chats, false);
                                                    cn7.c0(i10).s1(pkdVar.users, pkdVar.chats, true, false);
                                                    if (vdaVar2.l) {
                                                        vdaVar2.l = false;
                                                        for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                            vdaVar2.p.add(Long.valueOf(gj3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                        }
                                                        arrayList6.clear();
                                                        vdaVar2.h.clear();
                                                    }
                                                    arrayList6.addAll(pkdVar.reactions);
                                                    if (pkdVar.reactions.isEmpty()) {
                                                        vdaVar2.m = false;
                                                    } else {
                                                        vdaVar2.m = true;
                                                    }
                                                    String str2 = pkdVar.next_offset;
                                                    vdaVar2.n = str2;
                                                    if (TextUtils.isEmpty(str2)) {
                                                        vdaVar2.m = false;
                                                    }
                                                    if (storyItem5.views == null) {
                                                        storyItem5.views = new wuc();
                                                    }
                                                    int i12 = vdaVar2.a;
                                                    int i13 = pkdVar.count;
                                                    boolean z6 = i12 != i13;
                                                    vdaVar2.a = i13;
                                                    if (z6) {
                                                        ex7.f(i10).k(ex7.E5, new Object[0]);
                                                    }
                                                } else {
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        vdaVar2.a = 0;
                                                    }
                                                    vdaVar2.m = false;
                                                }
                                                ug4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + vdaVar2.m);
                                                for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                    ((wda) arrayList5.get(i14)).c(vdaVar2);
                                                }
                                                if (arrayList6.size() < 20 && vdaVar2.m) {
                                                    vdaVar2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b4 = 0;
                            final vda vdaVar2 = this.b;
                            final int[] iArr2 = r2;
                            nm.h3(new Runnable() { // from class: uda
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i2;
                                    TL_stories.StoryItem storyItem2;
                                    boolean z2;
                                    boolean z3;
                                    boolean z4;
                                    byte b42 = b4;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    TLObject tLObject2 = tLObject;
                                    int[] iArr22 = iArr2;
                                    vda vdaVar22 = vdaVar2;
                                    switch (b42) {
                                        case 0:
                                            ArrayList arrayList = vdaVar22.r;
                                            ArrayList arrayList2 = vdaVar22.h;
                                            int i3 = vdaVar22.d;
                                            TL_stories.StoryItem storyItem3 = vdaVar22.b;
                                            ArrayList arrayList3 = vdaVar22.g;
                                            if (iArr22[0] != vdaVar22.o) {
                                                ug4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                break;
                                            } else {
                                                vdaVar22.e = false;
                                                vdaVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    rkd rkdVar = (rkd) tLObject2;
                                                    sp6 sp6Var = mk7.w1(i3).S1().M;
                                                    if (rkdVar.views != null) {
                                                        int i4 = 0;
                                                        while (i4 < rkdVar.views.size()) {
                                                            ruc rucVar = rkdVar.views.get(i4);
                                                            TL_stories.StoryItem storyItem4 = storyItem3;
                                                            if (sp6Var.d(rucVar.user_id)) {
                                                                sp6Var.k(rucVar.user_id, Boolean.valueOf(rucVar.blocked_my_stories_from));
                                                            }
                                                            i4++;
                                                            storyItem3 = storyItem4;
                                                        }
                                                    }
                                                    storyItem2 = storyItem3;
                                                    mk7.w1(i3).o4(rkdVar.users, false);
                                                    mk7.w1(i3).h4(rkdVar.chats, false);
                                                    cn7.c0(i3).s1(rkdVar.users, rkdVar.chats, true, false);
                                                    if (vdaVar22.l) {
                                                        vdaVar22.l = false;
                                                        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                            vdaVar22.p.add(Long.valueOf(((ruc) arrayList3.get(i5)).user_id));
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2.clear();
                                                    }
                                                    boolean z5 = vdaVar22.q;
                                                    ArrayList<ruc> arrayList4 = rkdVar.views;
                                                    if (z5) {
                                                        arrayList2.addAll(arrayList4);
                                                        vdaVar22.a();
                                                    } else {
                                                        arrayList3.addAll(arrayList4);
                                                    }
                                                    if (rkdVar.views.isEmpty()) {
                                                        z2 = false;
                                                        vdaVar22.m = false;
                                                    } else {
                                                        vdaVar22.m = true;
                                                        z2 = false;
                                                    }
                                                    String str = rkdVar.next_offset;
                                                    vdaVar22.n = str;
                                                    if (TextUtils.isEmpty(str)) {
                                                        vdaVar22.m = z2;
                                                    }
                                                    vuc vucVar = storyItem2.views;
                                                    if (vucVar == null) {
                                                        vucVar = new wuc();
                                                        storyItem2.views = vucVar;
                                                    }
                                                    if (rkdVar.count > vucVar.views_count) {
                                                        vucVar.recent_viewers.clear();
                                                        int i6 = 0;
                                                        while (true) {
                                                            int min = Math.min(3, rkdVar.users.size());
                                                            vuc vucVar2 = storyItem2.views;
                                                            if (i6 < min) {
                                                                i6 = zkg.f(i6, 1, rkdVar.users.get(i6).id, vucVar2.recent_viewers);
                                                            } else {
                                                                z3 = true;
                                                                vucVar2.views_count = rkdVar.count;
                                                                vucVar = vucVar2;
                                                                z4 = true;
                                                            }
                                                        }
                                                    } else {
                                                        z3 = true;
                                                        z4 = false;
                                                    }
                                                    int i7 = vucVar.reactions_count;
                                                    int i8 = rkdVar.reactions_count;
                                                    if (i7 != i8) {
                                                        vucVar.reactions_count = i8;
                                                    } else {
                                                        z3 = z4;
                                                    }
                                                    if (z3) {
                                                        i2 = 0;
                                                        ex7.f(i3).k(ex7.E5, new Object[0]);
                                                    } else {
                                                        i2 = 0;
                                                    }
                                                } else {
                                                    i2 = 0;
                                                    storyItem2 = storyItem3;
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        vdaVar22.a = 0;
                                                    }
                                                    vdaVar22.m = false;
                                                }
                                                ug4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + vdaVar22.m);
                                                for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                    ((wda) arrayList.get(i9)).c(vdaVar22);
                                                }
                                                if (arrayList3.size() < 20 && vdaVar22.m) {
                                                    vdaVar22.c();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = vdaVar22.r;
                                            TL_stories.StoryItem storyItem5 = vdaVar22.b;
                                            int i10 = vdaVar22.d;
                                            ArrayList arrayList6 = vdaVar22.i;
                                            if (iArr22[0] != vdaVar22.o) {
                                                ug4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                break;
                                            } else {
                                                vdaVar22.e = false;
                                                vdaVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    pkd pkdVar = (pkd) tLObject2;
                                                    mk7.w1(i10).o4(pkdVar.users, false);
                                                    mk7.w1(i10).h4(pkdVar.chats, false);
                                                    cn7.c0(i10).s1(pkdVar.users, pkdVar.chats, true, false);
                                                    if (vdaVar22.l) {
                                                        vdaVar22.l = false;
                                                        for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                            vdaVar22.p.add(Long.valueOf(gj3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                        }
                                                        arrayList6.clear();
                                                        vdaVar22.h.clear();
                                                    }
                                                    arrayList6.addAll(pkdVar.reactions);
                                                    if (pkdVar.reactions.isEmpty()) {
                                                        vdaVar22.m = false;
                                                    } else {
                                                        vdaVar22.m = true;
                                                    }
                                                    String str2 = pkdVar.next_offset;
                                                    vdaVar22.n = str2;
                                                    if (TextUtils.isEmpty(str2)) {
                                                        vdaVar22.m = false;
                                                    }
                                                    if (storyItem5.views == null) {
                                                        storyItem5.views = new wuc();
                                                    }
                                                    int i12 = vdaVar22.a;
                                                    int i13 = pkdVar.count;
                                                    boolean z6 = i12 != i13;
                                                    vdaVar22.a = i13;
                                                    if (z6) {
                                                        ex7.f(i10).k(ex7.E5, new Object[0]);
                                                    }
                                                } else {
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        vdaVar22.a = 0;
                                                    }
                                                    vdaVar22.m = false;
                                                }
                                                ug4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + vdaVar22.m);
                                                for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                    ((wda) arrayList5.get(i14)).c(vdaVar22);
                                                }
                                                if (arrayList6.size() < 20 && vdaVar22.m) {
                                                    vdaVar22.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
            this.o = sendRequest;
            final int[] iArr = {sendRequest};
            return;
        }
        nde ndeVar = new nde();
        ndeVar.id = storyItem.id;
        ndeVar.peer = mk7.w1(i).n1(j);
        if (this.q) {
            ndeVar.just_contacts = false;
            ndeVar.reactions_first = true;
        } else {
            if (!TextUtils.isEmpty(kdaVar.c)) {
                ndeVar.q = kdaVar.c;
            }
            ndeVar.just_contacts = kdaVar.b;
            ndeVar.reactions_first = kdaVar.a;
        }
        ndeVar.limit = (this.l || this.g.size() < 20) ? 20 : 100;
        String str = this.n;
        ndeVar.offset = str;
        if (str == null) {
            ndeVar.offset = "";
        }
        this.e = true;
        ug4.b("SelfStoryViewsPage load next " + storyItem.id + " " + this.l + " offset=" + ndeVar.offset + " q" + ndeVar.q + " " + ndeVar.just_contacts + " " + ndeVar.reactions_first);
        int sendRequest2 = ConnectionsManager.getInstance(i).sendRequest(ndeVar, new RequestDelegate(this) { // from class: tda
            public final /* synthetic */ vda b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                switch (b2) {
                    case 0:
                        final byte b3 = 1;
                        final vda vdaVar = this.b;
                        final int[] iArr2 = r2;
                        nm.h3(new Runnable() { // from class: uda
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i2;
                                TL_stories.StoryItem storyItem2;
                                boolean z2;
                                boolean z3;
                                boolean z4;
                                byte b42 = b3;
                                TLRPC.TL_error tL_error2 = tL_error;
                                TLObject tLObject2 = tLObject;
                                int[] iArr22 = iArr2;
                                vda vdaVar22 = vdaVar;
                                switch (b42) {
                                    case 0:
                                        ArrayList arrayList = vdaVar22.r;
                                        ArrayList arrayList2 = vdaVar22.h;
                                        int i3 = vdaVar22.d;
                                        TL_stories.StoryItem storyItem3 = vdaVar22.b;
                                        ArrayList arrayList3 = vdaVar22.g;
                                        if (iArr22[0] != vdaVar22.o) {
                                            ug4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                            break;
                                        } else {
                                            vdaVar22.e = false;
                                            vdaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                rkd rkdVar = (rkd) tLObject2;
                                                sp6 sp6Var = mk7.w1(i3).S1().M;
                                                if (rkdVar.views != null) {
                                                    int i4 = 0;
                                                    while (i4 < rkdVar.views.size()) {
                                                        ruc rucVar = rkdVar.views.get(i4);
                                                        TL_stories.StoryItem storyItem4 = storyItem3;
                                                        if (sp6Var.d(rucVar.user_id)) {
                                                            sp6Var.k(rucVar.user_id, Boolean.valueOf(rucVar.blocked_my_stories_from));
                                                        }
                                                        i4++;
                                                        storyItem3 = storyItem4;
                                                    }
                                                }
                                                storyItem2 = storyItem3;
                                                mk7.w1(i3).o4(rkdVar.users, false);
                                                mk7.w1(i3).h4(rkdVar.chats, false);
                                                cn7.c0(i3).s1(rkdVar.users, rkdVar.chats, true, false);
                                                if (vdaVar22.l) {
                                                    vdaVar22.l = false;
                                                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                        vdaVar22.p.add(Long.valueOf(((ruc) arrayList3.get(i5)).user_id));
                                                    }
                                                    arrayList3.clear();
                                                    arrayList2.clear();
                                                }
                                                boolean z5 = vdaVar22.q;
                                                ArrayList<ruc> arrayList4 = rkdVar.views;
                                                if (z5) {
                                                    arrayList2.addAll(arrayList4);
                                                    vdaVar22.a();
                                                } else {
                                                    arrayList3.addAll(arrayList4);
                                                }
                                                if (rkdVar.views.isEmpty()) {
                                                    z2 = false;
                                                    vdaVar22.m = false;
                                                } else {
                                                    vdaVar22.m = true;
                                                    z2 = false;
                                                }
                                                String str2 = rkdVar.next_offset;
                                                vdaVar22.n = str2;
                                                if (TextUtils.isEmpty(str2)) {
                                                    vdaVar22.m = z2;
                                                }
                                                vuc vucVar = storyItem2.views;
                                                if (vucVar == null) {
                                                    vucVar = new wuc();
                                                    storyItem2.views = vucVar;
                                                }
                                                if (rkdVar.count > vucVar.views_count) {
                                                    vucVar.recent_viewers.clear();
                                                    int i6 = 0;
                                                    while (true) {
                                                        int min = Math.min(3, rkdVar.users.size());
                                                        vuc vucVar2 = storyItem2.views;
                                                        if (i6 < min) {
                                                            i6 = zkg.f(i6, 1, rkdVar.users.get(i6).id, vucVar2.recent_viewers);
                                                        } else {
                                                            z3 = true;
                                                            vucVar2.views_count = rkdVar.count;
                                                            vucVar = vucVar2;
                                                            z4 = true;
                                                        }
                                                    }
                                                } else {
                                                    z3 = true;
                                                    z4 = false;
                                                }
                                                int i7 = vucVar.reactions_count;
                                                int i8 = rkdVar.reactions_count;
                                                if (i7 != i8) {
                                                    vucVar.reactions_count = i8;
                                                } else {
                                                    z3 = z4;
                                                }
                                                if (z3) {
                                                    i2 = 0;
                                                    ex7.f(i3).k(ex7.E5, new Object[0]);
                                                } else {
                                                    i2 = 0;
                                                }
                                            } else {
                                                i2 = 0;
                                                storyItem2 = storyItem3;
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    vdaVar22.a = 0;
                                                }
                                                vdaVar22.m = false;
                                            }
                                            ug4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + vdaVar22.m);
                                            for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                ((wda) arrayList.get(i9)).c(vdaVar22);
                                            }
                                            if (arrayList3.size() < 20 && vdaVar22.m) {
                                                vdaVar22.c();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList5 = vdaVar22.r;
                                        TL_stories.StoryItem storyItem5 = vdaVar22.b;
                                        int i10 = vdaVar22.d;
                                        ArrayList arrayList6 = vdaVar22.i;
                                        if (iArr22[0] != vdaVar22.o) {
                                            ug4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                            break;
                                        } else {
                                            vdaVar22.e = false;
                                            vdaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                pkd pkdVar = (pkd) tLObject2;
                                                mk7.w1(i10).o4(pkdVar.users, false);
                                                mk7.w1(i10).h4(pkdVar.chats, false);
                                                cn7.c0(i10).s1(pkdVar.users, pkdVar.chats, true, false);
                                                if (vdaVar22.l) {
                                                    vdaVar22.l = false;
                                                    for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                        vdaVar22.p.add(Long.valueOf(gj3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                    }
                                                    arrayList6.clear();
                                                    vdaVar22.h.clear();
                                                }
                                                arrayList6.addAll(pkdVar.reactions);
                                                if (pkdVar.reactions.isEmpty()) {
                                                    vdaVar22.m = false;
                                                } else {
                                                    vdaVar22.m = true;
                                                }
                                                String str22 = pkdVar.next_offset;
                                                vdaVar22.n = str22;
                                                if (TextUtils.isEmpty(str22)) {
                                                    vdaVar22.m = false;
                                                }
                                                if (storyItem5.views == null) {
                                                    storyItem5.views = new wuc();
                                                }
                                                int i12 = vdaVar22.a;
                                                int i13 = pkdVar.count;
                                                boolean z6 = i12 != i13;
                                                vdaVar22.a = i13;
                                                if (z6) {
                                                    ex7.f(i10).k(ex7.E5, new Object[0]);
                                                }
                                            } else {
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    vdaVar22.a = 0;
                                                }
                                                vdaVar22.m = false;
                                            }
                                            ug4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + vdaVar22.m);
                                            for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                ((wda) arrayList5.get(i14)).c(vdaVar22);
                                            }
                                            if (arrayList6.size() < 20 && vdaVar22.m) {
                                                vdaVar22.c();
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b4 = 0;
                        final vda vdaVar2 = this.b;
                        final int[] iArr22 = r2;
                        nm.h3(new Runnable() { // from class: uda
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i2;
                                TL_stories.StoryItem storyItem2;
                                boolean z2;
                                boolean z3;
                                boolean z4;
                                byte b42 = b4;
                                TLRPC.TL_error tL_error2 = tL_error;
                                TLObject tLObject2 = tLObject;
                                int[] iArr222 = iArr22;
                                vda vdaVar22 = vdaVar2;
                                switch (b42) {
                                    case 0:
                                        ArrayList arrayList = vdaVar22.r;
                                        ArrayList arrayList2 = vdaVar22.h;
                                        int i3 = vdaVar22.d;
                                        TL_stories.StoryItem storyItem3 = vdaVar22.b;
                                        ArrayList arrayList3 = vdaVar22.g;
                                        if (iArr222[0] != vdaVar22.o) {
                                            ug4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                            break;
                                        } else {
                                            vdaVar22.e = false;
                                            vdaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                rkd rkdVar = (rkd) tLObject2;
                                                sp6 sp6Var = mk7.w1(i3).S1().M;
                                                if (rkdVar.views != null) {
                                                    int i4 = 0;
                                                    while (i4 < rkdVar.views.size()) {
                                                        ruc rucVar = rkdVar.views.get(i4);
                                                        TL_stories.StoryItem storyItem4 = storyItem3;
                                                        if (sp6Var.d(rucVar.user_id)) {
                                                            sp6Var.k(rucVar.user_id, Boolean.valueOf(rucVar.blocked_my_stories_from));
                                                        }
                                                        i4++;
                                                        storyItem3 = storyItem4;
                                                    }
                                                }
                                                storyItem2 = storyItem3;
                                                mk7.w1(i3).o4(rkdVar.users, false);
                                                mk7.w1(i3).h4(rkdVar.chats, false);
                                                cn7.c0(i3).s1(rkdVar.users, rkdVar.chats, true, false);
                                                if (vdaVar22.l) {
                                                    vdaVar22.l = false;
                                                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                        vdaVar22.p.add(Long.valueOf(((ruc) arrayList3.get(i5)).user_id));
                                                    }
                                                    arrayList3.clear();
                                                    arrayList2.clear();
                                                }
                                                boolean z5 = vdaVar22.q;
                                                ArrayList<ruc> arrayList4 = rkdVar.views;
                                                if (z5) {
                                                    arrayList2.addAll(arrayList4);
                                                    vdaVar22.a();
                                                } else {
                                                    arrayList3.addAll(arrayList4);
                                                }
                                                if (rkdVar.views.isEmpty()) {
                                                    z2 = false;
                                                    vdaVar22.m = false;
                                                } else {
                                                    vdaVar22.m = true;
                                                    z2 = false;
                                                }
                                                String str2 = rkdVar.next_offset;
                                                vdaVar22.n = str2;
                                                if (TextUtils.isEmpty(str2)) {
                                                    vdaVar22.m = z2;
                                                }
                                                vuc vucVar = storyItem2.views;
                                                if (vucVar == null) {
                                                    vucVar = new wuc();
                                                    storyItem2.views = vucVar;
                                                }
                                                if (rkdVar.count > vucVar.views_count) {
                                                    vucVar.recent_viewers.clear();
                                                    int i6 = 0;
                                                    while (true) {
                                                        int min = Math.min(3, rkdVar.users.size());
                                                        vuc vucVar2 = storyItem2.views;
                                                        if (i6 < min) {
                                                            i6 = zkg.f(i6, 1, rkdVar.users.get(i6).id, vucVar2.recent_viewers);
                                                        } else {
                                                            z3 = true;
                                                            vucVar2.views_count = rkdVar.count;
                                                            vucVar = vucVar2;
                                                            z4 = true;
                                                        }
                                                    }
                                                } else {
                                                    z3 = true;
                                                    z4 = false;
                                                }
                                                int i7 = vucVar.reactions_count;
                                                int i8 = rkdVar.reactions_count;
                                                if (i7 != i8) {
                                                    vucVar.reactions_count = i8;
                                                } else {
                                                    z3 = z4;
                                                }
                                                if (z3) {
                                                    i2 = 0;
                                                    ex7.f(i3).k(ex7.E5, new Object[0]);
                                                } else {
                                                    i2 = 0;
                                                }
                                            } else {
                                                i2 = 0;
                                                storyItem2 = storyItem3;
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    vdaVar22.a = 0;
                                                }
                                                vdaVar22.m = false;
                                            }
                                            ug4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + vdaVar22.m);
                                            for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                ((wda) arrayList.get(i9)).c(vdaVar22);
                                            }
                                            if (arrayList3.size() < 20 && vdaVar22.m) {
                                                vdaVar22.c();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList5 = vdaVar22.r;
                                        TL_stories.StoryItem storyItem5 = vdaVar22.b;
                                        int i10 = vdaVar22.d;
                                        ArrayList arrayList6 = vdaVar22.i;
                                        if (iArr222[0] != vdaVar22.o) {
                                            ug4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                            break;
                                        } else {
                                            vdaVar22.e = false;
                                            vdaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                pkd pkdVar = (pkd) tLObject2;
                                                mk7.w1(i10).o4(pkdVar.users, false);
                                                mk7.w1(i10).h4(pkdVar.chats, false);
                                                cn7.c0(i10).s1(pkdVar.users, pkdVar.chats, true, false);
                                                if (vdaVar22.l) {
                                                    vdaVar22.l = false;
                                                    for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                        vdaVar22.p.add(Long.valueOf(gj3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                    }
                                                    arrayList6.clear();
                                                    vdaVar22.h.clear();
                                                }
                                                arrayList6.addAll(pkdVar.reactions);
                                                if (pkdVar.reactions.isEmpty()) {
                                                    vdaVar22.m = false;
                                                } else {
                                                    vdaVar22.m = true;
                                                }
                                                String str22 = pkdVar.next_offset;
                                                vdaVar22.n = str22;
                                                if (TextUtils.isEmpty(str22)) {
                                                    vdaVar22.m = false;
                                                }
                                                if (storyItem5.views == null) {
                                                    storyItem5.views = new wuc();
                                                }
                                                int i12 = vdaVar22.a;
                                                int i13 = pkdVar.count;
                                                boolean z6 = i12 != i13;
                                                vdaVar22.a = i13;
                                                if (z6) {
                                                    ex7.f(i10).k(ex7.E5, new Object[0]);
                                                }
                                            } else {
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    vdaVar22.a = 0;
                                                }
                                                vdaVar22.m = false;
                                            }
                                            ug4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + vdaVar22.m);
                                            for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                ((wda) arrayList5.get(i14)).c(vdaVar22);
                                            }
                                            if (arrayList6.size() < 20 && vdaVar22.m) {
                                                vdaVar22.c();
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        this.o = sendRequest2;
        final int[] iArr2 = {sendRequest2};
    }

    public final void d() {
        if (this.o >= 0) {
            ConnectionsManager.getInstance(this.d).cancelRequest(this.o, false);
        }
        this.o = -1;
    }

    public final void e(kda kdaVar, boolean z, boolean z2) {
        kda kdaVar2 = new kda();
        kdaVar2.a = kdaVar.a;
        kdaVar2.b = kdaVar.b;
        kdaVar2.c = kdaVar.c;
        int i = 0;
        if (!z) {
            kdaVar2.b = false;
        }
        if (!z2) {
            kdaVar2.a = true;
        }
        kda kdaVar3 = this.s;
        if (kdaVar3.equals(kdaVar2)) {
            return;
        }
        kdaVar3.a = kdaVar2.a;
        kdaVar3.b = kdaVar2.b;
        kdaVar3.c = kdaVar2.c;
        if (this.f || !this.q) {
            d();
            this.g.clear();
            this.i.clear();
            this.l = true;
            this.e = false;
            this.m = true;
            this.n = "";
            c();
            return;
        }
        a();
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return;
            }
            ((wda) arrayList.get(i)).c(this);
            i++;
        }
    }
}
