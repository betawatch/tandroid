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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class xca {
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
    public final mca s = new mca();

    public xca(int i, long j, TL_stories.StoryItem storyItem) {
        TL_stories.StoryViews storyViews;
        this.d = i;
        this.b = storyItem;
        this.f = j < 0;
        this.c = j;
        TL_stories.StoryViews storyViews2 = storyItem.views;
        int i2 = storyViews2 == null ? 0 : storyViews2.views_count;
        this.a = i2;
        if (i2 < 200) {
            this.q = true;
        }
        boolean z = sgb.v(storyItem) && !glc.h(i).p();
        this.j = z;
        if (z && (storyViews = storyItem.views) != null && storyViews.reactions_count > 0) {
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
                if (mj7.s1(i).X1(l) != null) {
                    TL_stories.TL_storyView tL_storyView = new TL_stories.TL_storyView();
                    tL_storyView.user_id = longValue;
                    tL_storyView.date = 0;
                    this.g.add(tL_storyView);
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
        mca mcaVar = this.s;
        boolean z = mcaVar.b;
        ArrayList arrayList2 = this.h;
        if (z || !TextUtils.isEmpty(mcaVar.c)) {
            if (TextUtils.isEmpty(mcaVar.c)) {
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
            } else {
                str = mcaVar.c.trim().toLowerCase();
                str2 = ii6.D0().S0(str, true, false);
                str4 = o40.j(" ", str);
                str3 = o40.j(" ", str2);
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                TLRPC.User X1 = mj7.s1(this.d).X1(Long.valueOf(((TL_stories.StoryView) arrayList2.get(i)).user_id));
                boolean z2 = !mcaVar.b || (X1 != null && X1.contact);
                if (z2 && str != null) {
                    String lowerCase = by2.m(0, X1.first_name, X1.last_name).toLowerCase();
                    String p = tlc.p(X1);
                    String L3 = bm.L3(lowerCase);
                    if ((lowerCase == null || (!lowerCase.startsWith(str) && !lowerCase.contains(str4))) && !L3.startsWith(str2) && !L3.contains(str3) && (p == null || (!p.startsWith(str2) && !p.contains(str3)))) {
                        z2 = false;
                    }
                }
                if (z2) {
                    arrayList.add((TL_stories.StoryView) arrayList2.get(i));
                }
            }
        } else {
            arrayList.addAll(arrayList2);
        }
        if (mcaVar.a) {
            return;
        }
        Collections.sort(arrayList, Comparator$-CC.comparingInt(new hn((byte) 13)));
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
        mca mcaVar = this.s;
        int i = this.d;
        TL_stories.StoryItem storyItem = this.b;
        final byte b2 = 1;
        if (z) {
            TL_stories.TL_getStoryReactionsList tL_getStoryReactionsList = new TL_stories.TL_getStoryReactionsList();
            tL_getStoryReactionsList.forwards_first = mcaVar.a;
            tL_getStoryReactionsList.id = storyItem.id;
            tL_getStoryReactionsList.peer = mj7.s1(i).j1(j);
            tL_getStoryReactionsList.limit = (this.l || this.i.size() < 20) ? 20 : 100;
            String str = this.n;
            tL_getStoryReactionsList.offset = str;
            if (str == null) {
                tL_getStoryReactionsList.offset = "";
            } else {
                tL_getStoryReactionsList.flags |= 2;
            }
            this.e = true;
            cg4.b("SelfStoryViewsPage reactions load next " + storyItem.id + " " + this.l + " offset=" + tL_getStoryReactionsList.offset);
            int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tL_getStoryReactionsList, new RequestDelegate(this) { // from class: vca
                public final /* synthetic */ xca b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b) {
                        case 0:
                            final byte b3 = 1;
                            final xca xcaVar = this.b;
                            final int[] iArr = r2;
                            bm.f3(new Runnable() { // from class: wca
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
                                    xca xcaVar2 = xcaVar;
                                    switch (b4) {
                                        case 0:
                                            ArrayList arrayList = xcaVar2.r;
                                            ArrayList arrayList2 = xcaVar2.h;
                                            int i3 = xcaVar2.d;
                                            TL_stories.StoryItem storyItem3 = xcaVar2.b;
                                            ArrayList arrayList3 = xcaVar2.g;
                                            if (iArr2[0] != xcaVar2.o) {
                                                cg4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                break;
                                            } else {
                                                xcaVar2.e = false;
                                                xcaVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                    uo6 uo6Var = mj7.s1(i3).O1().M;
                                                    if (storyViewsList.views != null) {
                                                        int i4 = 0;
                                                        while (i4 < storyViewsList.views.size()) {
                                                            TL_stories.StoryView storyView = storyViewsList.views.get(i4);
                                                            TL_stories.StoryItem storyItem4 = storyItem3;
                                                            if (uo6Var.d(storyView.user_id)) {
                                                                uo6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                            }
                                                            i4++;
                                                            storyItem3 = storyItem4;
                                                        }
                                                    }
                                                    storyItem2 = storyItem3;
                                                    mj7.s1(i3).k4(storyViewsList.users, false);
                                                    mj7.s1(i3).d4(storyViewsList.chats, false);
                                                    am7.a0(i3).q1(storyViewsList.users, storyViewsList.chats, true, false);
                                                    if (xcaVar2.l) {
                                                        xcaVar2.l = false;
                                                        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                            xcaVar2.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i5)).user_id));
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2.clear();
                                                    }
                                                    boolean z5 = xcaVar2.q;
                                                    ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                    if (z5) {
                                                        arrayList2.addAll(arrayList4);
                                                        xcaVar2.a();
                                                    } else {
                                                        arrayList3.addAll(arrayList4);
                                                    }
                                                    if (storyViewsList.views.isEmpty()) {
                                                        z2 = false;
                                                        xcaVar2.m = false;
                                                    } else {
                                                        xcaVar2.m = true;
                                                        z2 = false;
                                                    }
                                                    String str2 = storyViewsList.next_offset;
                                                    xcaVar2.n = str2;
                                                    if (TextUtils.isEmpty(str2)) {
                                                        xcaVar2.m = z2;
                                                    }
                                                    TL_stories.StoryViews storyViews = storyItem2.views;
                                                    if (storyViews == null) {
                                                        storyViews = new TL_stories.TL_storyViews();
                                                        storyItem2.views = storyViews;
                                                    }
                                                    if (storyViewsList.count > storyViews.views_count) {
                                                        storyViews.recent_viewers.clear();
                                                        int i6 = 0;
                                                        while (true) {
                                                            int min = Math.min(3, storyViewsList.users.size());
                                                            TL_stories.StoryViews storyViews2 = storyItem2.views;
                                                            if (i6 < min) {
                                                                i6 = eaf.c(i6, 1, storyViewsList.users.get(i6).id, storyViews2.recent_viewers);
                                                            } else {
                                                                z3 = true;
                                                                storyViews2.views_count = storyViewsList.count;
                                                                storyViews = storyViews2;
                                                                z4 = true;
                                                            }
                                                        }
                                                    } else {
                                                        z3 = true;
                                                        z4 = false;
                                                    }
                                                    int i7 = storyViews.reactions_count;
                                                    int i8 = storyViewsList.reactions_count;
                                                    if (i7 != i8) {
                                                        storyViews.reactions_count = i8;
                                                    } else {
                                                        z3 = z4;
                                                    }
                                                    if (z3) {
                                                        i2 = 0;
                                                        sv7.f(i3).k(sv7.A5, new Object[0]);
                                                    } else {
                                                        i2 = 0;
                                                    }
                                                } else {
                                                    i2 = 0;
                                                    storyItem2 = storyItem3;
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        xcaVar2.a = 0;
                                                    }
                                                    xcaVar2.m = false;
                                                }
                                                cg4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + xcaVar2.m);
                                                for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                    ((yca) arrayList.get(i9)).c(xcaVar2);
                                                }
                                                if (arrayList3.size() < 20 && xcaVar2.m) {
                                                    xcaVar2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = xcaVar2.r;
                                            TL_stories.StoryItem storyItem5 = xcaVar2.b;
                                            int i10 = xcaVar2.d;
                                            ArrayList arrayList6 = xcaVar2.i;
                                            if (iArr2[0] != xcaVar2.o) {
                                                cg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                break;
                                            } else {
                                                xcaVar2.e = false;
                                                xcaVar2.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                    mj7.s1(i10).k4(tL_storyReactionsList.users, false);
                                                    mj7.s1(i10).d4(tL_storyReactionsList.chats, false);
                                                    am7.a0(i10).q1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                    if (xcaVar2.l) {
                                                        xcaVar2.l = false;
                                                        for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                            xcaVar2.p.add(Long.valueOf(si3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                        }
                                                        arrayList6.clear();
                                                        xcaVar2.h.clear();
                                                    }
                                                    arrayList6.addAll(tL_storyReactionsList.reactions);
                                                    if (tL_storyReactionsList.reactions.isEmpty()) {
                                                        xcaVar2.m = false;
                                                    } else {
                                                        xcaVar2.m = true;
                                                    }
                                                    String str3 = tL_storyReactionsList.next_offset;
                                                    xcaVar2.n = str3;
                                                    if (TextUtils.isEmpty(str3)) {
                                                        xcaVar2.m = false;
                                                    }
                                                    if (storyItem5.views == null) {
                                                        storyItem5.views = new TL_stories.TL_storyViews();
                                                    }
                                                    int i12 = xcaVar2.a;
                                                    int i13 = tL_storyReactionsList.count;
                                                    boolean z6 = i12 != i13;
                                                    xcaVar2.a = i13;
                                                    if (z6) {
                                                        sv7.f(i10).k(sv7.A5, new Object[0]);
                                                    }
                                                } else {
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        xcaVar2.a = 0;
                                                    }
                                                    xcaVar2.m = false;
                                                }
                                                cg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + xcaVar2.m);
                                                for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                    ((yca) arrayList5.get(i14)).c(xcaVar2);
                                                }
                                                if (arrayList6.size() < 20 && xcaVar2.m) {
                                                    xcaVar2.c();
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
                            final xca xcaVar2 = this.b;
                            final int[] iArr2 = r2;
                            bm.f3(new Runnable() { // from class: wca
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
                                    xca xcaVar22 = xcaVar2;
                                    switch (b42) {
                                        case 0:
                                            ArrayList arrayList = xcaVar22.r;
                                            ArrayList arrayList2 = xcaVar22.h;
                                            int i3 = xcaVar22.d;
                                            TL_stories.StoryItem storyItem3 = xcaVar22.b;
                                            ArrayList arrayList3 = xcaVar22.g;
                                            if (iArr22[0] != xcaVar22.o) {
                                                cg4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                                break;
                                            } else {
                                                xcaVar22.e = false;
                                                xcaVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                    uo6 uo6Var = mj7.s1(i3).O1().M;
                                                    if (storyViewsList.views != null) {
                                                        int i4 = 0;
                                                        while (i4 < storyViewsList.views.size()) {
                                                            TL_stories.StoryView storyView = storyViewsList.views.get(i4);
                                                            TL_stories.StoryItem storyItem4 = storyItem3;
                                                            if (uo6Var.d(storyView.user_id)) {
                                                                uo6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                            }
                                                            i4++;
                                                            storyItem3 = storyItem4;
                                                        }
                                                    }
                                                    storyItem2 = storyItem3;
                                                    mj7.s1(i3).k4(storyViewsList.users, false);
                                                    mj7.s1(i3).d4(storyViewsList.chats, false);
                                                    am7.a0(i3).q1(storyViewsList.users, storyViewsList.chats, true, false);
                                                    if (xcaVar22.l) {
                                                        xcaVar22.l = false;
                                                        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                            xcaVar22.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i5)).user_id));
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2.clear();
                                                    }
                                                    boolean z5 = xcaVar22.q;
                                                    ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                    if (z5) {
                                                        arrayList2.addAll(arrayList4);
                                                        xcaVar22.a();
                                                    } else {
                                                        arrayList3.addAll(arrayList4);
                                                    }
                                                    if (storyViewsList.views.isEmpty()) {
                                                        z2 = false;
                                                        xcaVar22.m = false;
                                                    } else {
                                                        xcaVar22.m = true;
                                                        z2 = false;
                                                    }
                                                    String str2 = storyViewsList.next_offset;
                                                    xcaVar22.n = str2;
                                                    if (TextUtils.isEmpty(str2)) {
                                                        xcaVar22.m = z2;
                                                    }
                                                    TL_stories.StoryViews storyViews = storyItem2.views;
                                                    if (storyViews == null) {
                                                        storyViews = new TL_stories.TL_storyViews();
                                                        storyItem2.views = storyViews;
                                                    }
                                                    if (storyViewsList.count > storyViews.views_count) {
                                                        storyViews.recent_viewers.clear();
                                                        int i6 = 0;
                                                        while (true) {
                                                            int min = Math.min(3, storyViewsList.users.size());
                                                            TL_stories.StoryViews storyViews2 = storyItem2.views;
                                                            if (i6 < min) {
                                                                i6 = eaf.c(i6, 1, storyViewsList.users.get(i6).id, storyViews2.recent_viewers);
                                                            } else {
                                                                z3 = true;
                                                                storyViews2.views_count = storyViewsList.count;
                                                                storyViews = storyViews2;
                                                                z4 = true;
                                                            }
                                                        }
                                                    } else {
                                                        z3 = true;
                                                        z4 = false;
                                                    }
                                                    int i7 = storyViews.reactions_count;
                                                    int i8 = storyViewsList.reactions_count;
                                                    if (i7 != i8) {
                                                        storyViews.reactions_count = i8;
                                                    } else {
                                                        z3 = z4;
                                                    }
                                                    if (z3) {
                                                        i2 = 0;
                                                        sv7.f(i3).k(sv7.A5, new Object[0]);
                                                    } else {
                                                        i2 = 0;
                                                    }
                                                } else {
                                                    i2 = 0;
                                                    storyItem2 = storyItem3;
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        xcaVar22.a = 0;
                                                    }
                                                    xcaVar22.m = false;
                                                }
                                                cg4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + xcaVar22.m);
                                                for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                    ((yca) arrayList.get(i9)).c(xcaVar22);
                                                }
                                                if (arrayList3.size() < 20 && xcaVar22.m) {
                                                    xcaVar22.c();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = xcaVar22.r;
                                            TL_stories.StoryItem storyItem5 = xcaVar22.b;
                                            int i10 = xcaVar22.d;
                                            ArrayList arrayList6 = xcaVar22.i;
                                            if (iArr22[0] != xcaVar22.o) {
                                                cg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                                break;
                                            } else {
                                                xcaVar22.e = false;
                                                xcaVar22.o = -1;
                                                if (tLObject2 != null) {
                                                    TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                    mj7.s1(i10).k4(tL_storyReactionsList.users, false);
                                                    mj7.s1(i10).d4(tL_storyReactionsList.chats, false);
                                                    am7.a0(i10).q1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                    if (xcaVar22.l) {
                                                        xcaVar22.l = false;
                                                        for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                            xcaVar22.p.add(Long.valueOf(si3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                        }
                                                        arrayList6.clear();
                                                        xcaVar22.h.clear();
                                                    }
                                                    arrayList6.addAll(tL_storyReactionsList.reactions);
                                                    if (tL_storyReactionsList.reactions.isEmpty()) {
                                                        xcaVar22.m = false;
                                                    } else {
                                                        xcaVar22.m = true;
                                                    }
                                                    String str3 = tL_storyReactionsList.next_offset;
                                                    xcaVar22.n = str3;
                                                    if (TextUtils.isEmpty(str3)) {
                                                        xcaVar22.m = false;
                                                    }
                                                    if (storyItem5.views == null) {
                                                        storyItem5.views = new TL_stories.TL_storyViews();
                                                    }
                                                    int i12 = xcaVar22.a;
                                                    int i13 = tL_storyReactionsList.count;
                                                    boolean z6 = i12 != i13;
                                                    xcaVar22.a = i13;
                                                    if (z6) {
                                                        sv7.f(i10).k(sv7.A5, new Object[0]);
                                                    }
                                                } else {
                                                    if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                        xcaVar22.a = 0;
                                                    }
                                                    xcaVar22.m = false;
                                                }
                                                cg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + xcaVar22.m);
                                                for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                    ((yca) arrayList5.get(i14)).c(xcaVar22);
                                                }
                                                if (arrayList6.size() < 20 && xcaVar22.m) {
                                                    xcaVar22.c();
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
        TL_stories.TL_stories_getStoryViewsList tL_stories_getStoryViewsList = new TL_stories.TL_stories_getStoryViewsList();
        tL_stories_getStoryViewsList.id = storyItem.id;
        tL_stories_getStoryViewsList.peer = mj7.s1(i).j1(j);
        if (this.q) {
            tL_stories_getStoryViewsList.q = "";
            tL_stories_getStoryViewsList.just_contacts = false;
            tL_stories_getStoryViewsList.reactions_first = true;
        } else {
            String str2 = mcaVar.c;
            tL_stories_getStoryViewsList.q = str2;
            if (!TextUtils.isEmpty(str2)) {
                tL_stories_getStoryViewsList.flags |= 2;
            }
            tL_stories_getStoryViewsList.just_contacts = mcaVar.b;
            tL_stories_getStoryViewsList.reactions_first = mcaVar.a;
        }
        tL_stories_getStoryViewsList.limit = (this.l || this.g.size() < 20) ? 20 : 100;
        String str3 = this.n;
        tL_stories_getStoryViewsList.offset = str3;
        if (str3 == null) {
            tL_stories_getStoryViewsList.offset = "";
        }
        this.e = true;
        cg4.b("SelfStoryViewsPage load next " + storyItem.id + " " + this.l + " offset=" + tL_stories_getStoryViewsList.offset + " q" + tL_stories_getStoryViewsList.q + " " + tL_stories_getStoryViewsList.just_contacts + " " + tL_stories_getStoryViewsList.reactions_first);
        int sendRequest2 = ConnectionsManager.getInstance(i).sendRequest(tL_stories_getStoryViewsList, new RequestDelegate(this) { // from class: vca
            public final /* synthetic */ xca b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                switch (b2) {
                    case 0:
                        final byte b3 = 1;
                        final xca xcaVar = this.b;
                        final int[] iArr2 = r2;
                        bm.f3(new Runnable() { // from class: wca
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
                                xca xcaVar22 = xcaVar;
                                switch (b42) {
                                    case 0:
                                        ArrayList arrayList = xcaVar22.r;
                                        ArrayList arrayList2 = xcaVar22.h;
                                        int i3 = xcaVar22.d;
                                        TL_stories.StoryItem storyItem3 = xcaVar22.b;
                                        ArrayList arrayList3 = xcaVar22.g;
                                        if (iArr22[0] != xcaVar22.o) {
                                            cg4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                            break;
                                        } else {
                                            xcaVar22.e = false;
                                            xcaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                uo6 uo6Var = mj7.s1(i3).O1().M;
                                                if (storyViewsList.views != null) {
                                                    int i4 = 0;
                                                    while (i4 < storyViewsList.views.size()) {
                                                        TL_stories.StoryView storyView = storyViewsList.views.get(i4);
                                                        TL_stories.StoryItem storyItem4 = storyItem3;
                                                        if (uo6Var.d(storyView.user_id)) {
                                                            uo6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                        }
                                                        i4++;
                                                        storyItem3 = storyItem4;
                                                    }
                                                }
                                                storyItem2 = storyItem3;
                                                mj7.s1(i3).k4(storyViewsList.users, false);
                                                mj7.s1(i3).d4(storyViewsList.chats, false);
                                                am7.a0(i3).q1(storyViewsList.users, storyViewsList.chats, true, false);
                                                if (xcaVar22.l) {
                                                    xcaVar22.l = false;
                                                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                        xcaVar22.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i5)).user_id));
                                                    }
                                                    arrayList3.clear();
                                                    arrayList2.clear();
                                                }
                                                boolean z5 = xcaVar22.q;
                                                ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                if (z5) {
                                                    arrayList2.addAll(arrayList4);
                                                    xcaVar22.a();
                                                } else {
                                                    arrayList3.addAll(arrayList4);
                                                }
                                                if (storyViewsList.views.isEmpty()) {
                                                    z2 = false;
                                                    xcaVar22.m = false;
                                                } else {
                                                    xcaVar22.m = true;
                                                    z2 = false;
                                                }
                                                String str22 = storyViewsList.next_offset;
                                                xcaVar22.n = str22;
                                                if (TextUtils.isEmpty(str22)) {
                                                    xcaVar22.m = z2;
                                                }
                                                TL_stories.StoryViews storyViews = storyItem2.views;
                                                if (storyViews == null) {
                                                    storyViews = new TL_stories.TL_storyViews();
                                                    storyItem2.views = storyViews;
                                                }
                                                if (storyViewsList.count > storyViews.views_count) {
                                                    storyViews.recent_viewers.clear();
                                                    int i6 = 0;
                                                    while (true) {
                                                        int min = Math.min(3, storyViewsList.users.size());
                                                        TL_stories.StoryViews storyViews2 = storyItem2.views;
                                                        if (i6 < min) {
                                                            i6 = eaf.c(i6, 1, storyViewsList.users.get(i6).id, storyViews2.recent_viewers);
                                                        } else {
                                                            z3 = true;
                                                            storyViews2.views_count = storyViewsList.count;
                                                            storyViews = storyViews2;
                                                            z4 = true;
                                                        }
                                                    }
                                                } else {
                                                    z3 = true;
                                                    z4 = false;
                                                }
                                                int i7 = storyViews.reactions_count;
                                                int i8 = storyViewsList.reactions_count;
                                                if (i7 != i8) {
                                                    storyViews.reactions_count = i8;
                                                } else {
                                                    z3 = z4;
                                                }
                                                if (z3) {
                                                    i2 = 0;
                                                    sv7.f(i3).k(sv7.A5, new Object[0]);
                                                } else {
                                                    i2 = 0;
                                                }
                                            } else {
                                                i2 = 0;
                                                storyItem2 = storyItem3;
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    xcaVar22.a = 0;
                                                }
                                                xcaVar22.m = false;
                                            }
                                            cg4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + xcaVar22.m);
                                            for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                ((yca) arrayList.get(i9)).c(xcaVar22);
                                            }
                                            if (arrayList3.size() < 20 && xcaVar22.m) {
                                                xcaVar22.c();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList5 = xcaVar22.r;
                                        TL_stories.StoryItem storyItem5 = xcaVar22.b;
                                        int i10 = xcaVar22.d;
                                        ArrayList arrayList6 = xcaVar22.i;
                                        if (iArr22[0] != xcaVar22.o) {
                                            cg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                            break;
                                        } else {
                                            xcaVar22.e = false;
                                            xcaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                mj7.s1(i10).k4(tL_storyReactionsList.users, false);
                                                mj7.s1(i10).d4(tL_storyReactionsList.chats, false);
                                                am7.a0(i10).q1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                if (xcaVar22.l) {
                                                    xcaVar22.l = false;
                                                    for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                        xcaVar22.p.add(Long.valueOf(si3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                    }
                                                    arrayList6.clear();
                                                    xcaVar22.h.clear();
                                                }
                                                arrayList6.addAll(tL_storyReactionsList.reactions);
                                                if (tL_storyReactionsList.reactions.isEmpty()) {
                                                    xcaVar22.m = false;
                                                } else {
                                                    xcaVar22.m = true;
                                                }
                                                String str32 = tL_storyReactionsList.next_offset;
                                                xcaVar22.n = str32;
                                                if (TextUtils.isEmpty(str32)) {
                                                    xcaVar22.m = false;
                                                }
                                                if (storyItem5.views == null) {
                                                    storyItem5.views = new TL_stories.TL_storyViews();
                                                }
                                                int i12 = xcaVar22.a;
                                                int i13 = tL_storyReactionsList.count;
                                                boolean z6 = i12 != i13;
                                                xcaVar22.a = i13;
                                                if (z6) {
                                                    sv7.f(i10).k(sv7.A5, new Object[0]);
                                                }
                                            } else {
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    xcaVar22.a = 0;
                                                }
                                                xcaVar22.m = false;
                                            }
                                            cg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + xcaVar22.m);
                                            for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                ((yca) arrayList5.get(i14)).c(xcaVar22);
                                            }
                                            if (arrayList6.size() < 20 && xcaVar22.m) {
                                                xcaVar22.c();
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
                        final xca xcaVar2 = this.b;
                        final int[] iArr22 = r2;
                        bm.f3(new Runnable() { // from class: wca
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
                                xca xcaVar22 = xcaVar2;
                                switch (b42) {
                                    case 0:
                                        ArrayList arrayList = xcaVar22.r;
                                        ArrayList arrayList2 = xcaVar22.h;
                                        int i3 = xcaVar22.d;
                                        TL_stories.StoryItem storyItem3 = xcaVar22.b;
                                        ArrayList arrayList3 = xcaVar22.g;
                                        if (iArr222[0] != xcaVar22.o) {
                                            cg4.b("SelfStoryViewsPage " + storyItem3.id + " localId != reqId");
                                            break;
                                        } else {
                                            xcaVar22.e = false;
                                            xcaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.StoryViewsList storyViewsList = (TL_stories.StoryViewsList) tLObject2;
                                                uo6 uo6Var = mj7.s1(i3).O1().M;
                                                if (storyViewsList.views != null) {
                                                    int i4 = 0;
                                                    while (i4 < storyViewsList.views.size()) {
                                                        TL_stories.StoryView storyView = storyViewsList.views.get(i4);
                                                        TL_stories.StoryItem storyItem4 = storyItem3;
                                                        if (uo6Var.d(storyView.user_id)) {
                                                            uo6Var.k(storyView.user_id, Boolean.valueOf(storyView.blocked_my_stories_from));
                                                        }
                                                        i4++;
                                                        storyItem3 = storyItem4;
                                                    }
                                                }
                                                storyItem2 = storyItem3;
                                                mj7.s1(i3).k4(storyViewsList.users, false);
                                                mj7.s1(i3).d4(storyViewsList.chats, false);
                                                am7.a0(i3).q1(storyViewsList.users, storyViewsList.chats, true, false);
                                                if (xcaVar22.l) {
                                                    xcaVar22.l = false;
                                                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                                        xcaVar22.p.add(Long.valueOf(((TL_stories.StoryView) arrayList3.get(i5)).user_id));
                                                    }
                                                    arrayList3.clear();
                                                    arrayList2.clear();
                                                }
                                                boolean z5 = xcaVar22.q;
                                                ArrayList<TL_stories.StoryView> arrayList4 = storyViewsList.views;
                                                if (z5) {
                                                    arrayList2.addAll(arrayList4);
                                                    xcaVar22.a();
                                                } else {
                                                    arrayList3.addAll(arrayList4);
                                                }
                                                if (storyViewsList.views.isEmpty()) {
                                                    z2 = false;
                                                    xcaVar22.m = false;
                                                } else {
                                                    xcaVar22.m = true;
                                                    z2 = false;
                                                }
                                                String str22 = storyViewsList.next_offset;
                                                xcaVar22.n = str22;
                                                if (TextUtils.isEmpty(str22)) {
                                                    xcaVar22.m = z2;
                                                }
                                                TL_stories.StoryViews storyViews = storyItem2.views;
                                                if (storyViews == null) {
                                                    storyViews = new TL_stories.TL_storyViews();
                                                    storyItem2.views = storyViews;
                                                }
                                                if (storyViewsList.count > storyViews.views_count) {
                                                    storyViews.recent_viewers.clear();
                                                    int i6 = 0;
                                                    while (true) {
                                                        int min = Math.min(3, storyViewsList.users.size());
                                                        TL_stories.StoryViews storyViews2 = storyItem2.views;
                                                        if (i6 < min) {
                                                            i6 = eaf.c(i6, 1, storyViewsList.users.get(i6).id, storyViews2.recent_viewers);
                                                        } else {
                                                            z3 = true;
                                                            storyViews2.views_count = storyViewsList.count;
                                                            storyViews = storyViews2;
                                                            z4 = true;
                                                        }
                                                    }
                                                } else {
                                                    z3 = true;
                                                    z4 = false;
                                                }
                                                int i7 = storyViews.reactions_count;
                                                int i8 = storyViewsList.reactions_count;
                                                if (i7 != i8) {
                                                    storyViews.reactions_count = i8;
                                                } else {
                                                    z3 = z4;
                                                }
                                                if (z3) {
                                                    i2 = 0;
                                                    sv7.f(i3).k(sv7.A5, new Object[0]);
                                                } else {
                                                    i2 = 0;
                                                }
                                            } else {
                                                i2 = 0;
                                                storyItem2 = storyItem3;
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    xcaVar22.a = 0;
                                                }
                                                xcaVar22.m = false;
                                            }
                                            cg4.b("SelfStoryViewsPage " + storyItem2.id + " response  totalItems " + arrayList3.size() + " has next " + xcaVar22.m);
                                            for (int i9 = i2; i9 < arrayList.size(); i9++) {
                                                ((yca) arrayList.get(i9)).c(xcaVar22);
                                            }
                                            if (arrayList3.size() < 20 && xcaVar22.m) {
                                                xcaVar22.c();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList5 = xcaVar22.r;
                                        TL_stories.StoryItem storyItem5 = xcaVar22.b;
                                        int i10 = xcaVar22.d;
                                        ArrayList arrayList6 = xcaVar22.i;
                                        if (iArr222[0] != xcaVar22.o) {
                                            cg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " localId != reqId");
                                            break;
                                        } else {
                                            xcaVar22.e = false;
                                            xcaVar22.o = -1;
                                            if (tLObject2 != null) {
                                                TL_stories.TL_storyReactionsList tL_storyReactionsList = (TL_stories.TL_storyReactionsList) tLObject2;
                                                mj7.s1(i10).k4(tL_storyReactionsList.users, false);
                                                mj7.s1(i10).d4(tL_storyReactionsList.chats, false);
                                                am7.a0(i10).q1(tL_storyReactionsList.users, tL_storyReactionsList.chats, true, false);
                                                if (xcaVar22.l) {
                                                    xcaVar22.l = false;
                                                    for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                        xcaVar22.p.add(Long.valueOf(si3.n(((TL_stories.StoryReaction) arrayList6.get(i11)).peer_id)));
                                                    }
                                                    arrayList6.clear();
                                                    xcaVar22.h.clear();
                                                }
                                                arrayList6.addAll(tL_storyReactionsList.reactions);
                                                if (tL_storyReactionsList.reactions.isEmpty()) {
                                                    xcaVar22.m = false;
                                                } else {
                                                    xcaVar22.m = true;
                                                }
                                                String str32 = tL_storyReactionsList.next_offset;
                                                xcaVar22.n = str32;
                                                if (TextUtils.isEmpty(str32)) {
                                                    xcaVar22.m = false;
                                                }
                                                if (storyItem5.views == null) {
                                                    storyItem5.views = new TL_stories.TL_storyViews();
                                                }
                                                int i12 = xcaVar22.a;
                                                int i13 = tL_storyReactionsList.count;
                                                boolean z6 = i12 != i13;
                                                xcaVar22.a = i13;
                                                if (z6) {
                                                    sv7.f(i10).k(sv7.A5, new Object[0]);
                                                }
                                            } else {
                                                if (tL_error2 != null && "MSG_ID_INVALID".equals(tL_error2.text)) {
                                                    xcaVar22.a = 0;
                                                }
                                                xcaVar22.m = false;
                                            }
                                            cg4.b("SelfStoryViewsPage reactions " + storyItem5.id + " response  totalItems " + arrayList6.size() + " has next " + xcaVar22.m);
                                            for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                                                ((yca) arrayList5.get(i14)).c(xcaVar22);
                                            }
                                            if (arrayList6.size() < 20 && xcaVar22.m) {
                                                xcaVar22.c();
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

    public final void e(mca mcaVar, boolean z, boolean z2) {
        mca mcaVar2 = new mca();
        mcaVar2.a = mcaVar.a;
        mcaVar2.b = mcaVar.b;
        mcaVar2.c = mcaVar.c;
        int i = 0;
        if (!z) {
            mcaVar2.b = false;
        }
        if (!z2) {
            mcaVar2.a = true;
        }
        mca mcaVar3 = this.s;
        if (mcaVar3.equals(mcaVar2)) {
            return;
        }
        mcaVar3.a = mcaVar2.a;
        mcaVar3.b = mcaVar2.b;
        mcaVar3.c = mcaVar2.c;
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
            ((yca) arrayList.get(i)).c(this);
            i++;
        }
    }
}
