// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import j$.util.Comparator$-CC;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class xfb {
    public static final Comparator X = Comparator$-CC.comparingInt(new tn(20));
    public ouc B;
    public final yl7 K;
    public int N;
    public boolean R;
    public iz S;
    public final ArrayList T;
    public boolean U;
    public boolean V;
    public final HashSet W;
    public final int a;
    public final igb k;
    public final SharedPreferences l;
    public boolean n;
    public String o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final HashSet t;
    public int u;
    public int v;
    public final qu3 w;
    public String y;
    public final sp6 b = new sp6();
    public final sp6 c = new sp6();
    public int d = 0;
    public final sp6 e = new sp6();
    public LongSparseIntArray f = new LongSparseIntArray();
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final sp6 i = new sp6();
    public final LongSparseIntArray j = new LongSparseIntArray();
    public final sp6 m = new sp6();
    public final sp6 x = new sp6();
    public boolean z = true;
    public boolean A = true;
    public final HashSet C = new HashSet();
    public final HashSet D = new HashSet();
    public final sp6 E = new sp6();
    public final sp6 F = new sp6();
    public final HashMap[] G = new HashMap[5];
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final b11 J = new b11(this, 11);
    public final HashSet L = new HashSet();
    public final sp6 M = new sp6();
    public boolean O = false;
    public boolean P = false;
    public long Q = 0;

    public xfb(int i) {
        this.o = "";
        byte b = 1;
        ArrayList arrayList = new ArrayList();
        this.T = arrayList;
        arrayList.add(new p8c());
        this.U = false;
        this.V = false;
        this.W = new HashSet();
        this.a = i;
        igb igbVar = new igb();
        igbVar.a = i;
        igbVar.b = cn7.c0(i);
        this.k = igbVar;
        SharedPreferences sharedPreferences = mk7.w1(i).d4;
        this.l = sharedPreferences;
        this.o = sharedPreferences.getString("last_stories_state", "");
        this.y = sharedPreferences.getString("last_stories_state_hidden", "");
        this.v = sharedPreferences.getInt("total_stores_hidden", 0);
        this.u = sharedPreferences.getInt("total_stores", 0);
        this.s = sharedPreferences.getBoolean("read_loaded", false);
        this.t = new HashSet(sharedPreferences.getStringSet("unsupported_stories_checked", new HashSet()));
        ouc oucVar = null;
        String string = sharedPreferences.getString("stories_stealth_mode", null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            try {
                oucVar = ouc.a(serializedData, serializedData.readInt32(true), true);
            } catch (Throwable th) {
                ug4.g(th, true);
            }
        }
        this.B = oucVar;
        igb igbVar2 = this.k;
        igbVar2.b.a.b(new ufb(igbVar2, new cfb(this, b), (byte) 4));
        this.K = new yl7((Object) this, i, (byte) 26);
        this.w = new qu3(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0073, code lost:
    
        if (r6 >= (r4 << 2)) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008f, code lost:
    
        if ((r6 * 0.6d) >= r4) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TLRPC.Document B(int i, TL_stories.StoryItem storyItem) {
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document a = jmd.a(storyItem.media);
        if (a == null || (arrayList = storyItem.media.alt_documents) == null) {
            return a;
        }
        int size = arrayList.size();
        boolean z = false;
        TLRPC.Document document = a;
        int i2 = 0;
        while (i2 < size) {
            TLRPC.Document document2 = arrayList.get(i2);
            i2++;
            TLRPC.Document document3 = document2;
            if (document3 != null && dc7.Y4(document3)) {
                long j = document3.size;
                if (j > 0 && j < document.size) {
                    document = document3;
                }
            }
        }
        if (document != a) {
            double K0 = dc7.K0(a);
            double d = a.size << 3;
            if (K0 <= 0.0d) {
                K0 = 15.0d;
            }
            long max = (long) (d / Math.max(1.0d, K0));
            long b = fu3.b();
            if (!a.p() && !a.s()) {
                if (!O(i, a)) {
                    if (!O(i, document)) {
                        if (F(i, a) != F(i, document)) {
                            z = F(i, a);
                        }
                    }
                }
                z = true;
            }
            if (!z) {
                return document;
            }
        }
        return a;
    }

    public static boolean F(int i, TLRPC.Document document) {
        String t = pg4.t(null, document);
        int lastIndexOf = t.lastIndexOf(46);
        if (pg4.I(i).V(t)) {
            return true;
        }
        File B = pg4.B(4);
        if (lastIndexOf > 0) {
            t = t.substring(0, lastIndexOf);
        }
        return new File(B, t.concat(".temp")).exists();
    }

    public static boolean O(int i, TLRPC.Document document) {
        if (!new File(pg4.B(6), pg4.t(null, document)).exists()) {
            pg4.I(i);
            if (!pg4.M(document, null, true, true).exists()) {
                return false;
            }
        }
        return true;
    }

    public static TL_stories.StoryItem e(TL_stories.StoryItem storyItem, TL_stories.StoryItem storyItem2) {
        if (storyItem2 == null) {
            return storyItem;
        }
        if (storyItem == null || !storyItem2.min) {
            return storyItem2;
        }
        storyItem.pinned = storyItem2.pinned;
        storyItem.isPublic = storyItem2.isPublic;
        storyItem.close_friends = storyItem2.close_friends;
        int i = storyItem2.date;
        if (i != 0) {
            storyItem.date = i;
        }
        int i2 = storyItem2.expire_date;
        if (i2 != 0) {
            storyItem.expire_date = i2;
        }
        storyItem.caption = storyItem2.caption;
        storyItem.entities = storyItem2.entities;
        TLRPC.MessageMedia messageMedia = storyItem2.media;
        if (messageMedia != null) {
            storyItem.media = messageMedia;
        }
        return storyItem;
    }

    public static String j0(List list) {
        if (list == null) {
            return "null";
        }
        String str = "";
        for (int i = 0; i < list.size(); i++) {
            try {
                if (i > 0) {
                    str = str + ", ";
                }
                str = str + ((TL_stories.StoryItem) list.get(i)).id + "@" + ((TL_stories.StoryItem) list.get(i)).dialogId;
            } catch (Exception unused) {
                return "err";
            }
        }
        return str;
    }

    public static String k0(ArrayList arrayList) {
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (i > 0) {
                    str = str + ", ";
                }
                TL_stories.StoryItem storyItem = ((dc7) arrayList.get(i)).l;
                str = storyItem == null ? str + "null" : str + storyItem.id + "@" + storyItem.dialogId;
            } catch (Exception unused) {
                return "err";
            }
        }
        return str;
    }

    public final lfb A(long j, boolean z) {
        sp6 sp6Var = this.F;
        lfb lfbVar = (lfb) sp6Var.f(j);
        if (lfbVar != null || !z) {
            return lfbVar;
        }
        lfb lfbVar2 = new lfb(this.a, j, this);
        sp6Var.k(j, lfbVar2);
        return lfbVar2;
    }

    public final int C(boolean z) {
        return z ? this.z ? Math.max(1, this.v) : this.h.size() : this.p ? Math.max(1, this.u) : this.g.size();
    }

    public final int D(int i, long j) {
        if (j == 0) {
            return 0;
        }
        flc flcVar = (flc) this.i.f(j);
        if (flcVar == null) {
            flcVar = y(j);
        }
        if (flcVar == null) {
            return 0;
        }
        if (j == t9f.h(this.a).e() && !Utilities.y((Collection) this.b.f(j))) {
            return 1;
        }
        int max = Math.max(flcVar.max_read_id, this.f.get(j, 0));
        boolean z = false;
        for (int i2 = 0; i2 < flcVar.stories.size(); i2++) {
            if (flcVar.stories.get(i2).media instanceof TLRPC.TL_messageMediaVideoStream) {
                return 3;
            }
            if ((i == 0 || flcVar.stories.get(i2).id == i) && flcVar.stories.get(i2).id > max) {
                if (flcVar.stories.get(i2).close_friends) {
                    return 2;
                }
                z = true;
            }
        }
        return (!P(j) && z) ? 1 : 0;
    }

    public final ArrayList E(long j) {
        return (ArrayList) this.b.f(j);
    }

    public final boolean G(long j) {
        flc flcVar = (flc) this.i.f(j);
        if (flcVar == null) {
            flcVar = y(j);
        }
        if (flcVar == null) {
            return false;
        }
        for (int size = flcVar.stories.size() - 1; size >= 0; size--) {
            TL_stories.StoryItem storyItem = flcVar.stories.get(size);
            if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
                return true;
            }
        }
        return false;
    }

    public final boolean H() {
        if (I()) {
            ArrayList arrayList = this.g;
            if (arrayList.isEmpty() || (arrayList.size() == 1 && gj3.n(((flc) arrayList.get(0)).peer) == t9f.h(this.a).n)) {
                return true;
            }
        }
        return false;
    }

    public final boolean I() {
        long j = t9f.h(this.a).n;
        flc flcVar = (flc) this.i.f(j);
        return ((flcVar == null || flcVar.stories.isEmpty()) && Utilities.y((Collection) this.b.f(j))) ? false : true;
    }

    public final boolean J(long j) {
        if (j == 0) {
            return false;
        }
        if (L(j) || P(j)) {
            return true;
        }
        flc flcVar = (flc) this.i.f(j);
        if (flcVar == null) {
            flcVar = y(j);
        }
        return (flcVar == null || flcVar.stories.isEmpty()) ? false : true;
    }

    public final boolean K(long j) {
        flc flcVar = (flc) this.i.f(j);
        if (flcVar == null) {
            flcVar = y(j);
        }
        if (flcVar == null) {
            return false;
        }
        if (j == t9f.h(this.a).e() && !Utilities.y((Collection) this.b.f(j))) {
            return true;
        }
        for (int i = 0; i < flcVar.stories.size(); i++) {
            TL_stories.StoryItem storyItem = flcVar.stories.get(i);
            if (storyItem != null && storyItem.id > flcVar.max_read_id) {
                return true;
            }
        }
        return false;
    }

    public final boolean L(long j) {
        ArrayList arrayList = (ArrayList) this.b.f(j);
        HashMap hashMap = (HashMap) this.e.f(j);
        if (arrayList == null || arrayList.isEmpty()) {
            return (hashMap == null || hashMap.isEmpty()) ? false : true;
        }
        return true;
    }

    public final boolean M(ruc rucVar) {
        if (rucVar == null) {
            return false;
        }
        long j = rucVar.user_id;
        sp6 sp6Var = this.M;
        if (sp6Var.d(j)) {
            return ((Boolean) sp6Var.f(rucVar.user_id)).booleanValue();
        }
        if (this.Q == 0) {
            return rucVar.blocked_my_stories_from || rucVar.blocked;
        }
        return this.L.contains(Long.valueOf(rucVar.user_id)) || rucVar.blocked_my_stories_from || rucVar.blocked;
    }

    public final boolean N(k2d k2dVar) {
        if (k2dVar != null) {
            return k2dVar.contact || k2dVar.id == mk7.w1(this.a).r4.u3.f();
        }
        return false;
    }

    public final boolean P(long j) {
        ArrayList arrayList = (ArrayList) this.b.f(j);
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        return ((wfb) h50.g(1, arrayList)).M;
    }

    public final void Q(long j) {
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = this.C;
        if (hashSet.contains(valueOf)) {
            return;
        }
        hashSet.add(Long.valueOf(j));
        ug4.b("StoriesController loadAllStoriesForDialog " + j);
        hde hdeVar = new hde();
        int i = this.a;
        hdeVar.peer = mk7.w1(i).n1(j);
        ConnectionsManager.getInstance(i).sendRequest(hdeVar, new ww2(this, j, (byte) 8));
    }

    public final void R() {
        if (this.P || this.O) {
            return;
        }
        this.P = true;
        awd awdVar = new awd();
        awdVar.my_stories_from = true;
        awdVar.offset = this.L.size();
        awdVar.limit = 25;
        ConnectionsManager.getInstance(this.a).sendRequest(awdVar, new afb(this, (byte) 1));
    }

    public final void S(boolean z) {
        String str;
        boolean z2;
        if (z) {
            if (this.r) {
                return;
            }
        } else if (this.q) {
            return;
        }
        if (this.n) {
            return;
        }
        boolean z3 = true;
        if (z) {
            this.r = true;
        } else {
            this.q = true;
        }
        fde fdeVar = new fde();
        if (z) {
            str = this.y;
            z2 = this.z;
        } else {
            str = this.o;
            z2 = this.p;
        }
        if (!TextUtils.isEmpty(str)) {
            fdeVar.state = str;
        }
        if (!z2 || TextUtils.isEmpty(str)) {
            z3 = false;
        } else {
            fdeVar.next = true;
        }
        fdeVar.hidden = z;
        ConnectionsManager.getInstance(this.a).sendRequest(fdeVar, new ffb(this, z, fdeVar, z3));
    }

    public final void T() {
        if (this.U || this.V) {
            return;
        }
        this.U = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new r0e((byte) 8), new afb(this, (byte) 0));
    }

    public final void U(final flc flcVar, final boolean z) {
        if (flcVar != null) {
            final long n = gj3.n(flcVar.peer);
            final long j = n * (z ? -1 : 1);
            Long valueOf = Long.valueOf(j);
            HashSet hashSet = this.D;
            if (hashSet.contains(valueOf)) {
                return;
            }
            ArrayList<Integer> arrayList = null;
            for (int i = 0; i < flcVar.stories.size(); i++) {
                if (flcVar.stories.get(i) instanceof TL_stories.TL_storyItemSkipped) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(Integer.valueOf(flcVar.stories.get(i).id));
                }
                if (arrayList != null && arrayList.size() > 14) {
                    break;
                }
            }
            if (arrayList != null) {
                hashSet.add(Long.valueOf(j));
                kde kdeVar = new kde();
                kdeVar.id = arrayList;
                int i2 = this.a;
                kdeVar.peer = mk7.w1(i2).n1(n);
                ConnectionsManager.getInstance(i2).sendRequest(kdeVar, new RequestDelegate() { // from class: efb
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        nm.h3(new dg4(xfb.this, j, z, flcVar, n, tLObject));
                    }
                });
            }
        }
    }

    public final void V() {
        if (this.A) {
            this.n = true;
            cfb cfbVar = new cfb(this, (byte) 2);
            igb igbVar = this.k;
            igbVar.b.a.b(new ufb(igbVar, cfbVar, (byte) 6));
        } else {
            S(false);
            S(true);
        }
        this.A = false;
    }

    public final void W(int i, long j) {
        nm.h3(new hz1((Object) this, j, i, (byte) 8));
    }

    public final boolean X(flc flcVar, TL_stories.StoryItem storyItem, boolean z) {
        if (storyItem != null && flcVar != null) {
            long n = gj3.n(flcVar.peer);
            if (storyItem.justUploaded) {
                storyItem.justUploaded = false;
            }
            int i = this.f.get(n);
            int max = Math.max(flcVar.max_read_id, Math.max(i, storyItem.id));
            int i2 = this.a;
            dz7.o0.b(new uy7(dz7.n(i2), n, max, (byte) 1));
            flcVar.max_read_id = max;
            this.f.put(n, max);
            if (max > i) {
                if (!z) {
                    this.k.i(max, n);
                }
                pde pdeVar = new pde();
                pdeVar.peer = mk7.w1(i2).n1(n);
                pdeVar.max_id = storyItem.id;
                ConnectionsManager.getInstance(i2).sendRequest(pdeVar, null);
                ex7.f(i2).k(ex7.O5, new Object[0]);
                return true;
            }
        }
        return false;
    }

    public final void Y(long j, TL_stories.StoryItem storyItem) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        if (storyItem.attachPath == null) {
            int i = this.a;
            if (bu3.q(i).f()) {
                TLRPC.MessageMedia messageMedia = storyItem.media;
                boolean z = messageMedia != null && dc7.Y4(jmd.a(messageMedia));
                storyItem.dialogId = j;
                TLRPC.MessageMedia messageMedia2 = storyItem.media;
                if (z) {
                    TLRPC.PhotoSize y = pg4.y(jmd.a(messageMedia2).thumbs, 1000, false, null, false);
                    pg4.I(i).a0(B(i, storyItem), storyItem, 0, 1);
                    pg4.I(i).Y(au5.c(y, jmd.a(storyItem.media)), storyItem, "jpg", 0, 1);
                } else {
                    TLRPC.Photo photo = messageMedia2 == null ? null : messageMedia2.photo;
                    if (photo != null && (arrayList = photo.sizes) != null) {
                        pg4.I(i).Y(au5.i(pg4.y(arrayList, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), photo), storyItem, "jpg", 0, 1);
                    }
                }
                if (storyItem.media_areas != null) {
                    for (int i2 = 0; i2 < Math.min(2, storyItem.media_areas.size()); i2++) {
                        if (storyItem.media_areas.get(i2) instanceof wdc) {
                            af9 e = af9.e(((wdc) storyItem.media_areas.get(i2)).reaction);
                            if (e.f != null) {
                                lsb lsbVar = (lsb) zz6.e0(i).r.get(e.f);
                                if (lsbVar != null) {
                                    pg4.I(i).a0(lsbVar.select_animation, e, 0, 0);
                                }
                            } else {
                                cn cnVar = new cn(1, i, e.g);
                                cnVar.m = true;
                                cnVar.t();
                            }
                        }
                    }
                }
            }
        }
    }

    public final void Z(flc flcVar) {
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= flcVar.stories.size()) {
                break;
            }
            if (flcVar.stories.get(i2).id > flcVar.max_read_id) {
                i = i2;
                break;
            }
            i2++;
        }
        if (flcVar.stories.isEmpty()) {
            return;
        }
        long n = gj3.n(flcVar.peer);
        Y(n, flcVar.stories.get(i));
        if (i > 0) {
            Y(n, flcVar.stories.get(i - 1));
        }
        if (i < flcVar.stories.size() - 1) {
            Y(n, flcVar.stories.get(i + 1));
        }
    }

    public final void a(int i, long j, ArrayList arrayList) {
        lfb A = A(j, true);
        A.getClass();
        xfb xfbVar = A.j;
        zde zdeVar = new zde();
        int i2 = A.a;
        zdeVar.peer = mk7.w1(i2).n1(A.b);
        zdeVar.album_id = i;
        zdeVar.add_stories = new ArrayList<>(arrayList.size());
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            zdeVar.add_stories.add(Integer.valueOf(((TL_stories.StoryItem) obj).id));
        }
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
            ArrayList<Integer> arrayList2 = storyItem.albums;
            if (arrayList2 == null) {
                ArrayList<Integer> arrayList3 = new ArrayList<>();
                storyItem.albums = arrayList3;
                arrayList3.add(Integer.valueOf(i));
            } else if (!arrayList2.contains(Integer.valueOf(i))) {
                storyItem.albums.add(Integer.valueOf(i));
            }
        }
        ConnectionsManager.getInstance(i2).sendRequest(zdeVar, null);
        pfb z = xfbVar.z(0, i, A.b, false);
        if (z != null) {
            z.D(arrayList, true);
        }
        ArrayList arrayList4 = A.h;
        int size3 = arrayList4.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList4.get(i5);
            i5++;
            pfb z2 = xfbVar.z(0, ((qfb) obj3).a, A.b, false);
            if (z2 != null) {
                z2.E(i, zdeVar.add_stories, false);
            }
        }
    }

    public final void a0(jkd jkdVar, boolean z, boolean z2, boolean z3) {
        ArrayList<TL_stories.StoryItem> arrayList;
        ArrayList arrayList2 = this.h;
        ArrayList arrayList3 = this.g;
        if (!z3) {
            if (z) {
                arrayList2.clear();
            } else {
                arrayList3.clear();
            }
        }
        if (z21.a) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < jkdVar.peer_stories.size(); i++) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(gj3.n(jkdVar.peer_stories.get(i).peer));
            }
            ug4.b("StoriesController cache=" + z2 + " hidden=" + z + " processAllStoriesResponse {" + ((Object) sb) + "}");
        }
        int i2 = this.a;
        mk7.w1(i2).o4(jkdVar.users, z2);
        mk7.w1(i2).h4(jkdVar.chats, z2);
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        for (int i3 = 0; i3 < jkdVar.peer_stories.size(); i3++) {
            flc flcVar = jkdVar.peer_stories.get(i3);
            long n = gj3.n(flcVar.peer);
            int i4 = 0;
            while (true) {
                int size = flcVar.stories.size();
                arrayList = flcVar.stories;
                if (i4 >= size) {
                    break;
                }
                TL_stories.StoryItem storyItem = arrayList.get(i4);
                if ((storyItem instanceof TL_stories.TL_storyItemDeleted) || ((storyItem instanceof TL_stories.TL_storyItem) && currentTime > storyItem.expire_date && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream))) {
                    dz7.o0.b(new uy7(dz7.n(i2), n, storyItem.id, (byte) 0));
                    flcVar.stories.remove(i4);
                    i4--;
                }
                i4++;
            }
            if (arrayList.isEmpty()) {
                this.i.l(n);
            } else {
                d0(n, flcVar);
                int i5 = 0;
                while (i5 < 2) {
                    ArrayList arrayList4 = i5 == 0 ? arrayList2 : arrayList3;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList4.size()) {
                            break;
                        }
                        if (gj3.n(((flc) arrayList4.get(i6)).peer) == n) {
                            arrayList4.remove(i6);
                            break;
                        }
                        i6++;
                    }
                    i5++;
                }
                if (n > 0) {
                    k2d b2 = mk7.w1(i2).b2(Long.valueOf(n));
                    if (b2 != null) {
                        if (b2.stories_hidden) {
                            d(flcVar);
                        } else {
                            arrayList3.add(flcVar);
                            Z(flcVar);
                        }
                    }
                } else {
                    bxb O0 = mk7.w1(i2).O0(Long.valueOf(-n));
                    if (O0 != null) {
                        if (O0.stories_hidden) {
                            d(flcVar);
                        } else {
                            arrayList3.add(flcVar);
                            Z(flcVar);
                        }
                    }
                }
            }
        }
        if (!z2) {
            ArrayList<flc> arrayList5 = jkdVar.peer_stories;
            sd sdVar = new sd((byte) 10);
            igb igbVar = this.k;
            igbVar.b.a.b(new a67(igbVar, arrayList5, z3, z, sdVar, (byte) 6));
        }
        yl7 yl7Var = this.K;
        nm.r(yl7Var);
        yl7Var.run();
    }

    public final void b(int i, long j, TL_stories.StoryItem storyItem) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        a(i, j, arrayList);
    }

    public final void b0(e1d e1dVar) {
        k2d k2dVar;
        if (e1dVar.story == null) {
            return;
        }
        long n = gj3.n(e1dVar.peer);
        if (n == 0) {
            ug4.b("StoriesController can't update story dialogId == 0");
            return;
        }
        byte b = 8;
        igb igbVar = this.k;
        if (n > 0) {
            k2dVar = mk7.w1(this.a).b2(Long.valueOf(n));
            if (k2dVar != null && (N(k2dVar) || k2dVar.self)) {
                igbVar.b.a.b(new ufb(igbVar, e1dVar, b));
            }
        } else {
            igbVar.b.a.b(new ufb(igbVar, e1dVar, b));
            k2dVar = null;
        }
        nm.h3(new hb9((Object) this, n, (Object) e1dVar, (Object) k2dVar, (byte) 10));
    }

    public final void c(long j, wfb wfbVar, sp6 sp6Var, boolean z) {
        ArrayList arrayList = (ArrayList) sp6Var.f(j);
        if (z && (arrayList == null || arrayList.isEmpty())) {
            this.d = 0;
        }
        if (arrayList == null) {
            arrayList = zt6.s(sp6Var, j);
        }
        arrayList.add(wfbVar);
    }

    public final void c0(long j, flc flcVar) {
        d0(j, flcVar);
        byte b = 1;
        igb igbVar = this.k;
        int i = this.a;
        if (j <= 0) {
            if (qe2.j0(mk7.w1(i).O0(Long.valueOf(-j)))) {
                igbVar.b.a.b(new hgb(igbVar, flcVar, b));
            }
        } else {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
            if (N(b2) || b2.self) {
                igbVar.b.a.b(new hgb(igbVar, flcVar, b));
            }
        }
    }

    public final void d(flc flcVar) {
        ArrayList arrayList;
        long n = gj3.n(flcVar.peer);
        int i = this.a;
        if (n == t9f.h(i).e()) {
            return;
        }
        int i2 = 0;
        boolean z = false;
        while (true) {
            arrayList = this.h;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (gj3.n(((flc) arrayList.get(i2)).peer) == n) {
                z = true;
            }
            i2++;
        }
        if (!z) {
            arrayList.add(flcVar);
        }
        mk7.w1(i).B();
    }

    public final void d0(long j, flc flcVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        ArrayList<TL_stories.StoryItem> arrayList2;
        sp6 sp6Var = this.i;
        flc flcVar2 = (flc) sp6Var.f(j);
        if (flcVar2 != null && (arrayList = flcVar2.stories) != null && !arrayList.isEmpty() && flcVar != null && (arrayList2 = flcVar.stories) != null && !arrayList2.isEmpty()) {
            for (int i = 0; i < flcVar.stories.size(); i++) {
                if (flcVar.stories.get(i) instanceof TL_stories.TL_storyItemSkipped) {
                    int i2 = flcVar.stories.get(i).id;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= flcVar2.stories.size()) {
                            break;
                        }
                        if (flcVar2.stories.get(i3).id == i2 && (flcVar2.stories.get(i3) instanceof TL_stories.TL_storyItem)) {
                            flcVar.stories.set(i, flcVar2.stories.get(i3));
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        sp6Var.k(j, flcVar);
    }

    public final void e0(int i, long j, ArrayList arrayList) {
        lfb A = A(j, true);
        A.getClass();
        xfb xfbVar = A.j;
        zde zdeVar = new zde();
        int i2 = A.a;
        zdeVar.peer = mk7.w1(i2).n1(A.b);
        zdeVar.album_id = i;
        zdeVar.delete_stories = new ArrayList<>(arrayList.size());
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            zdeVar.delete_stories.add(Integer.valueOf(((TL_stories.StoryItem) obj).id));
        }
        int size2 = arrayList.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList.get(i5);
            i5++;
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
            ArrayList<Integer> arrayList2 = storyItem.albums;
            if (arrayList2 != null) {
                arrayList2.remove(Integer.valueOf(i));
                if (storyItem.albums.isEmpty()) {
                    storyItem.albums = null;
                }
            }
        }
        ConnectionsManager.getInstance(i2).sendRequest(zdeVar, null);
        pfb z = xfbVar.z(0, i, A.b, false);
        if (z != null) {
            z.A(arrayList);
        }
        ArrayList arrayList3 = A.h;
        int size3 = arrayList3.size();
        while (i3 < size3) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            pfb z2 = xfbVar.z(0, ((qfb) obj3).a, A.b, false);
            if (z2 != null) {
                z2.E(i, zdeVar.delete_stories, true);
            }
        }
    }

    public final void f(flc flcVar) {
        bxb O0;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        ArrayList arrayList2;
        long n = gj3.n(flcVar.peer);
        k2d k2dVar = null;
        int i = this.a;
        if (n > 0) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(n));
            if (b2 == null) {
                ug4.b("StoriesController can't apply story user == null");
                return;
            } else {
                k2dVar = b2;
                O0 = null;
            }
        } else {
            O0 = mk7.w1(i).O0(Long.valueOf(-n));
            if (O0 == null) {
                ug4.b("StoriesController can't apply story chat == null");
                return;
            }
        }
        int i2 = 0;
        while (true) {
            arrayList = this.g;
            z = true;
            if (i2 >= arrayList.size()) {
                z2 = false;
                break;
            } else {
                if (gj3.n(((flc) arrayList.get(i2)).peer) == n) {
                    arrayList.remove(i2);
                    z2 = true;
                    break;
                }
                i2++;
            }
        }
        int i3 = 0;
        while (true) {
            arrayList2 = this.h;
            if (i3 >= arrayList2.size()) {
                break;
            }
            if (gj3.n(((flc) arrayList2.get(i3)).peer) == n) {
                arrayList2.remove(i3);
                z2 = true;
                break;
            }
            i3++;
        }
        if ((k2dVar == null || !k2dVar.stories_hidden) && (O0 == null || !O0.stories_hidden)) {
            z = false;
        }
        if (z21.a) {
            ug4.b("StoriesController move user stories to first hidden=" + z + " did=" + n);
        }
        if (z) {
            arrayList2.add(0, flcVar);
        } else {
            arrayList.add(0, flcVar);
        }
        if (!z2) {
            Q(n);
        }
        mk7.w1(i).B();
    }

    public final void f0(int i, long j, ubf ubfVar) {
        flc x = x(j);
        if (x != null) {
            for (int i2 = 0; i2 < x.stories.size(); i2++) {
                if (x.stories.get(i2).id == i && !(x.stories.get(i2) instanceof TL_stories.TL_storyItemSkipped)) {
                    ubfVar.a(x.stories.get(i2));
                    return;
                }
            }
        }
        long j2 = (i + j) << 12;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.E.f(j2);
        if (storyItem != null) {
            ubfVar.a(storyItem);
            return;
        }
        kde kdeVar = new kde();
        kdeVar.id.add(Integer.valueOf(i));
        int i3 = this.a;
        kdeVar.peer = mk7.w1(i3).n1(j);
        ConnectionsManager.getInstance(i3).sendRequest(kdeVar, new hfb(this, j2, ubfVar));
    }

    public final boolean g(long j) {
        bxb O0;
        if (j >= 0 || (O0 = mk7.w1(this.a).O0(Long.valueOf(-j))) == null) {
            return false;
        }
        if (O0.creator) {
            return true;
        }
        TLRPC.TL_chatAdminRights tL_chatAdminRights = O0.admin_rights;
        return tL_chatAdminRights != null && tL_chatAdminRights.edit_stories;
    }

    public final void g0(long j, boolean z) {
        LongSparseIntArray longSparseIntArray = this.j;
        if (z) {
            longSparseIntArray.put(j, 1);
        } else {
            longSparseIntArray.delete(j);
        }
    }

    public final boolean h(long j) {
        return t9f.h(this.a).e() == j || g(j);
    }

    public final void h0(ouc oucVar) {
        this.B = oucVar;
        int i = this.a;
        ex7.f(i).k(ex7.M5, new Object[0]);
        SharedPreferences.Editor edit = mk7.w1(i).d4.edit();
        if (oucVar == null) {
            edit.remove("stories_stealth_mode").apply();
            return;
        }
        SerializedData serializedData = new SerializedData(oucVar.getObjectSize());
        oucVar.serializeToStream(serializedData);
        edit.putString("stories_stealth_mode", Utilities.f(serializedData.toByteArray())).apply();
    }

    public final boolean i(long j) {
        k2d b2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        int i = this.a;
        if (j >= 0) {
            return j > 0 && (b2 = mk7.w1(i).b2(Long.valueOf(j))) != null && b2.bot && b2.bot_can_edit;
        }
        bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
        if (O0 == null || !qe2.R(O0)) {
            return false;
        }
        return O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_stories);
    }

    public final void i0(long j, TL_stories.StoryItem storyItem, af9 af9Var) {
        if (storyItem == null) {
            return;
        }
        tde tdeVar = new tde();
        tdeVar.story_id = storyItem.id;
        int i = this.a;
        tdeVar.peer = mk7.w1(i).n1(j);
        if (af9Var == null) {
            tdeVar.reaction = new TLRPC.TL_reactionEmpty();
            storyItem.flags &= -32769;
            storyItem.sent_reaction = null;
        } else if (af9Var.g != 0) {
            TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = new TLRPC.TL_reactionCustomEmoji();
            tL_reactionCustomEmoji.document_id = af9Var.g;
            tdeVar.reaction = tL_reactionCustomEmoji;
            storyItem.flags |= 32768;
            storyItem.sent_reaction = tL_reactionCustomEmoji;
        } else if (af9Var.f != null) {
            TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
            tL_reactionEmoji.emoticon = af9Var.f;
            tdeVar.reaction = tL_reactionEmoji;
            storyItem.flags |= 32768;
            storyItem.sent_reaction = tL_reactionEmoji;
        }
        s0(j, storyItem, false);
        ConnectionsManager.getInstance(i).sendRequest(tdeVar, new bg1((byte) 2));
    }

    public final void j(long j, ubf ubfVar, boolean z, ule uleVar) {
        xce xceVar = new xce();
        int i = this.a;
        xceVar.peer = mk7.w1(i).n1(j);
        ConnectionsManager.getInstance(i).sendRequest(xceVar, new ju0((Object) this, z, j, (Object) ubfVar, (Object) uleVar, (byte) 4), 1024);
    }

    public final void k(flc flcVar) {
        if (flcVar == null || flcVar.stories == null) {
            return;
        }
        int i = 0;
        while (i < flcVar.stories.size()) {
            if (mgb.w(this.a, flcVar.stories.get(i))) {
                flcVar.stories.remove(i);
                i--;
            }
            i++;
        }
        flcVar.checkedExpired = true;
    }

    public final void l(ArrayList arrayList) {
        int i;
        ArrayList<TL_stories.StoryItem> arrayList2;
        int i2 = 0;
        boolean z = false;
        while (true) {
            int size = arrayList.size();
            i = this.a;
            if (i2 >= size) {
                break;
            }
            flc flcVar = (flc) arrayList.get(i2);
            long n = gj3.n(flcVar.peer);
            int i3 = 0;
            while (true) {
                int size2 = flcVar.stories.size();
                arrayList2 = flcVar.stories;
                if (i3 >= size2) {
                    break;
                }
                if (mgb.w(i, arrayList2.get(i3))) {
                    flcVar.stories.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (arrayList2.isEmpty() && !L(n)) {
                this.i.l(n);
                arrayList.remove(flcVar);
                z = true;
            }
            i2++;
        }
        if (z) {
            ex7.f(i).k(ex7.E5, new Object[0]);
        }
    }

    public final void l0(long j, boolean z, boolean z2) {
        flc flcVar;
        ArrayList arrayList = this.h;
        ArrayList arrayList2 = this.g;
        if (z) {
            arrayList2 = arrayList;
            arrayList = arrayList2;
        }
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                flcVar = null;
                break;
            } else {
                if (gj3.n(((flc) arrayList.get(i)).peer) == j) {
                    flcVar = (flc) arrayList.remove(i);
                    break;
                }
                i++;
            }
        }
        if (flcVar != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList2.size()) {
                    arrayList2.add(0, flcVar);
                    yl7 yl7Var = this.K;
                    nm.r(yl7Var);
                    yl7Var.run();
                    break;
                }
                if (gj3.n(((flc) arrayList2.get(i2)).peer) == j) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        int i3 = this.a;
        ex7.f(i3).k(ex7.E5, new Object[0]);
        mk7.w1(i3).B();
        if (z2) {
            if (j >= 0) {
                k2d b2 = mk7.w1(i3).b2(Long.valueOf(j));
                b2.stories_hidden = z;
                cn7.c0(i3).s1(Collections.singletonList(b2), null, false, true);
                mk7.w1(i3).n4(b2, false, false);
            } else {
                bxb O0 = mk7.w1(i3).O0(Long.valueOf(-j));
                O0.stories_hidden = z;
                cn7.c0(i3).s1(null, Collections.singletonList(O0), false, true);
                mk7.w1(i3).f4(O0, false);
            }
            wde wdeVar = new wde();
            wdeVar.peer = mk7.w1(i3).n1(j);
            wdeVar.hidden = z;
            ConnectionsManager.getInstance(i3).sendRequest(wdeVar, new bg1((byte) 2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(TLRPC.TL_error tL_error) {
        boolean z;
        String str;
        int i = this.a;
        if (tL_error != null && (str = tL_error.text) != null) {
            long j = 0;
            z = true;
            if (str.startsWith("STORY_SEND_FLOOD_WEEKLY_")) {
                try {
                    j = Long.parseLong(tL_error.text.substring(24));
                } catch (Exception unused) {
                }
                this.S = new iz(2, 0, j);
            } else if (tL_error.text.startsWith("STORY_SEND_FLOOD_MONTHLY_")) {
                try {
                    j = Long.parseLong(tL_error.text.substring(25));
                } catch (Exception unused2) {
                }
                this.S = new iz(3, 0, j);
            } else if (tL_error.text.equals("STORIES_TOO_MUCH")) {
                this.S = new iz(1, 0, 0L);
            } else if (tL_error.text.equals("PREMIUM_ACCOUNT_REQUIRED")) {
                mk7 w1 = mk7.w1(i);
                if ("enabled".equals(w1.X3)) {
                    SharedPreferences.Editor edit = w1.d4.edit();
                    w1.X3 = "premium";
                    edit.putString("storiesPosting", "premium").apply();
                    ex7.f(i).k(ex7.c3, new Object[0]);
                }
            }
            if (z) {
                ex7.f(i).k(ex7.e3, new Object[0]);
            }
            return z;
        }
        z = false;
        if (z) {
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m0(long j, boolean z, boolean z2) {
        pwd pwdVar;
        int i = this.a;
        g8c n1 = mk7.w1(i).n1(j);
        if (n1 instanceof o8c) {
            return;
        }
        this.M.k(j, Boolean.valueOf(z));
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = this.L;
        if (hashSet.contains(valueOf) != z) {
            if (z) {
                hashSet.add(Long.valueOf(j));
                this.N++;
            } else {
                hashSet.remove(Long.valueOf(j));
                this.N--;
            }
        }
        if (z2) {
            if (z) {
                vvd vvdVar = new vvd();
                vvdVar.my_stories_from = true;
                vvdVar.id = n1;
                pwdVar = vvdVar;
            } else {
                pwd pwdVar2 = new pwd();
                pwdVar2.my_stories_from = true;
                pwdVar2.id = n1;
                pwdVar = pwdVar2;
            }
            ConnectionsManager.getInstance(i).sendRequest(pwdVar, null);
        }
        ex7.f(i).k(ex7.d3, new Object[0]);
    }

    public final iz n() {
        ArrayList<TL_stories.StoryItem> arrayList;
        int i = this.a;
        int f = t9f.h(i).p() ? mk7.w1(i).r4.O1.f() : mk7.w1(i).r4.N1.f();
        ArrayList arrayList2 = (ArrayList) this.c.f(t9f.h(i).e());
        int size = arrayList2 == null ? 0 : arrayList2.size();
        flc x = x(t9f.h(i).e());
        if (x != null && (arrayList = x.stories) != null) {
            size += arrayList.size();
        }
        if (size >= f) {
            return new iz(1, 0, 0L);
        }
        if (this.R) {
            return this.S;
        }
        xce xceVar = new xce();
        xceVar.peer = mk7.w1(i).n1(t9f.h(i).e());
        ConnectionsManager.getInstance(i).sendRequest(xceVar, new afb(this, (byte) 5), 1024);
        return null;
    }

    public final void n0(long j, List list) {
        ArrayList arrayList;
        StringBuilder o = nu8.o(j, "updateDeletedStoriesInLists ", " storyItems[");
        o.append(list.size());
        o.append("] {");
        o.append(j0(list));
        o.append("}");
        ug4.b(o.toString());
        pfb z = z(0, -1, j, false);
        pfb z2 = z(1, -1, j, false);
        if (z != null) {
            z.A(list);
        }
        if (z2 != null) {
            z2.A(list);
        }
        int i = 0;
        lfb A = A(j, false);
        if (A == null || (arrayList = A.h) == null) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pfb z3 = z(0, ((qfb) obj).a, j, false);
            if (z3 != null) {
                z3.A(list);
            }
        }
    }

    public final void o(int i, long j) {
        String str = "240:" + j + ":" + i;
        HashSet hashSet = this.W;
        if (hashSet.contains(str) || this.t.contains(str)) {
            return;
        }
        hashSet.add(str);
        kde kdeVar = new kde();
        int i2 = this.a;
        kdeVar.peer = mk7.w1(i2).n1(j);
        kdeVar.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(i2).sendRequest(kdeVar, new yh((Object) this, i, (Object) str, j, (byte) 8));
    }

    public final void o0(long j, List list, boolean z) {
        flc flcVar;
        boolean z2;
        int i = this.a;
        if (j > 0) {
            l2d c2 = mk7.w1(i).c2(j);
            if (c2 == null) {
                return;
            }
            if (c2.stories == null) {
                if (!z) {
                    return;
                }
                glc glcVar = new glc();
                c2.stories = glcVar;
                glcVar.peer = mk7.w1(i).C1(j);
                c2.stories.max_read_id = w(j);
            }
            flcVar = c2.stories;
        } else {
            dxb P0 = mk7.w1(i).P0(-j);
            if (P0 == null) {
                return;
            }
            if (P0.stories == null) {
                if (!z) {
                    return;
                }
                glc glcVar2 = new glc();
                P0.stories = glcVar2;
                glcVar2.peer = mk7.w1(i).C1(j);
                P0.stories.max_read_id = w(j);
            }
            flcVar = P0.stories;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) list.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 >= flcVar.stories.size()) {
                    z2 = false;
                    break;
                }
                if (flcVar.stories.get(i3).id == storyItem.id) {
                    boolean z3 = storyItem instanceof TL_stories.TL_storyItemDeleted;
                    ArrayList<TL_stories.StoryItem> arrayList = flcVar.stories;
                    z2 = true;
                    if (z3) {
                        arrayList.remove(i3);
                    } else {
                        TL_stories.StoryItem storyItem2 = arrayList.get(i3);
                        storyItem = e(storyItem2, storyItem);
                        flcVar.stories.set(i3, storyItem);
                        if (storyItem.attachPath == null) {
                            storyItem.attachPath = storyItem2.attachPath;
                        }
                        if (storyItem.firstFramePath == null) {
                            storyItem.firstFramePath = storyItem2.firstFramePath;
                        }
                        h50.q(storyItem.id, new StringBuilder("StoriesController update story for full peer storyId="));
                    }
                } else {
                    i3++;
                }
            }
            if (!z2) {
                if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    h50.q(storyItem.id, new StringBuilder("StoriesController story is not found, but already deleted storyId="));
                } else if (z) {
                    h50.q(storyItem.id, new StringBuilder("StoriesController add new story for full peer storyId="));
                    flcVar.stories.add(storyItem);
                    flcVar.checkedExpired = false;
                }
            }
        }
    }

    public final void p() {
        this.s = false;
        this.y = "";
        this.o = "";
        this.l.edit().putBoolean("stories_loaded", false).remove("last_stories_state").putBoolean("stories_loaded_hidden", false).remove("last_stories_state_hidden").putBoolean("read_loaded", false).apply();
        qu3 qu3Var = this.w;
        Objects.requireNonNull(qu3Var);
        nm.h3(new qwa((Object) qu3Var, (byte) 22));
        V();
        if (this.s) {
            return;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(new r0e((byte) 7), new afb(this, (byte) 4));
    }

    public final void p0(long j, flc flcVar) {
        flc flcVar2;
        if (flcVar == null || (flcVar2 = (flc) this.i.f(j)) == null) {
            return;
        }
        ug4.b("StoriesController update stories from full peer " + j);
        for (int i = 0; i < flcVar2.stories.size(); i++) {
            if (flcVar2.stories.get(i) instanceof TL_stories.TL_storyItemSkipped) {
                int i2 = flcVar2.stories.get(i).id;
                int i3 = 0;
                while (true) {
                    if (i3 >= flcVar.stories.size()) {
                        break;
                    }
                    if (flcVar.stories.get(i3).id == i2 && (flcVar.stories.get(i3) instanceof TL_stories.TL_storyItem)) {
                        flcVar2.stories.set(i, flcVar.stories.get(i3));
                        break;
                    }
                    i3++;
                }
            }
        }
    }

    public final void q(long j, String str, ubf ubfVar) {
        lfb A = A(j, true);
        int i = A.a;
        if (A.i) {
            return;
        }
        A.i = true;
        yce yceVar = new yce();
        yceVar.stories = new ArrayList<>();
        yceVar.peer = mk7.w1(i).n1(A.b);
        yceVar.title = str;
        ConnectionsManager.getInstance(i).sendRequest(yceVar, new sua(A, ubfVar, (byte) 14));
    }

    public final void q0(long j, List list, boolean z) {
        ArrayList arrayList;
        StringBuilder o = nu8.o(j, "updateStoriesInLists ", " storyItems[");
        o.append(list.size());
        o.append("] {");
        o.append(j0(list));
        o.append("}");
        ug4.b(o.toString());
        pfb z2 = z(0, -1, j, false);
        pfb z3 = z(1, -1, j, false);
        if (z2 != null) {
            z2.D(list, z);
        }
        if (z3 != null) {
            z3.D(list, z);
        }
        ArrayList arrayList2 = this.I;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((kfb) obj).D(list, z);
        }
        lfb A = A(j, false);
        if (A == null || (arrayList = A.h) == null) {
            return;
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            pfb z4 = z(0, ((qfb) obj2).a, j, false);
            if (z4 != null) {
                z4.D(list, z);
            }
        }
    }

    public final void r(ArrayList arrayList, long j) {
        dxb P0;
        flc flcVar;
        l2d c2;
        ade adeVar = new ade();
        int i = this.a;
        adeVar.peer = mk7.w1(i).n1(j);
        sp6 sp6Var = this.i;
        flc flcVar2 = (flc) sp6Var.f(j);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                if (flcVar2 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= flcVar2.stories.size()) {
                            break;
                        }
                        if (flcVar2.stories.get(i3).id == storyItem.id) {
                            flcVar2.stories.remove(i3);
                            if (flcVar2.stories.isEmpty()) {
                                sp6Var.l(j);
                            }
                        } else {
                            i3++;
                        }
                    }
                }
                adeVar.id.add(Integer.valueOf(storyItem.id));
            }
        }
        if (j < 0 ? !((P0 = mk7.w1(i).P0(-j)) == null || (flcVar = P0.stories) == null) : !((c2 = mk7.w1(i).c2(j)) == null || (flcVar = c2.stories) == null)) {
            flcVar2 = flcVar;
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i4);
            if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted) && flcVar2 != null) {
                int i5 = 0;
                while (true) {
                    if (i5 >= flcVar2.stories.size()) {
                        break;
                    }
                    if (flcVar2.stories.get(i5).id == storyItem2.id) {
                        flcVar2.stories.remove(i5);
                        break;
                    }
                    i5++;
                }
            }
        }
        ConnectionsManager.getInstance(i).sendRequest(adeVar, new afb(this, (byte) 2));
        n0(j, arrayList);
        ArrayList<Integer> arrayList2 = adeVar.id;
        igb igbVar = this.k;
        igbVar.b.a.b(new l3a((Object) igbVar, (Object) arrayList2, j, (byte) 9));
        ex7.f(i).k(ex7.E5, new Object[0]);
    }

    public final void r0(long j, ArrayList arrayList, boolean z, xw1 xw1Var) {
        xde xdeVar = new xde();
        xdeVar.id = new ArrayList<>();
        flc x = x(j);
        for (int i = 0; i < arrayList.size(); i++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i);
            if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                storyItem.pinned = z;
                xdeVar.id.add(Integer.valueOf(storyItem.id));
                if (x != null) {
                    for (int i2 = 0; i2 < x.stories.size(); i2++) {
                        if (x.stories.get(i2).id == storyItem.id) {
                            x.stories.get(i2).pinned = z;
                            this.k.k(j, storyItem);
                        }
                    }
                }
            }
        }
        ug4.b("StoriesController updateStoriesPinned");
        q0(j, arrayList, false);
        o0(j, arrayList, false);
        xdeVar.pinned = z;
        int i3 = this.a;
        xdeVar.peer = mk7.w1(i3).n1(j);
        ConnectionsManager.getInstance(i3).sendRequest(xdeVar, new dra(xw1Var, (byte) 6));
    }

    public final wfb s(long j, TL_stories.StoryItem storyItem) {
        HashMap hashMap = (HashMap) this.e.f(j);
        if (hashMap == null || hashMap.isEmpty()) {
            return null;
        }
        return (wfb) hashMap.get(Integer.valueOf(storyItem.id));
    }

    public final void s0(long j, TL_stories.StoryItem storyItem, boolean z) {
        String str;
        StringBuilder o = nu8.o(j, "StoriesController updateStoryItem ", " ");
        if (storyItem == null) {
            str = "null";
        } else {
            str = storyItem.id + "@" + storyItem.dialogId;
        }
        o.append(str);
        ug4.b(o.toString());
        q0(j, Collections.singletonList(storyItem), z);
        this.k.k(j, storyItem);
        o0(j, Collections.singletonList(storyItem), false);
    }

    public final TL_stories.StoryItem t(int i, long j) {
        flc flcVar = (flc) this.i.f(j);
        if (flcVar == null) {
            return null;
        }
        for (int i2 = 0; i2 < flcVar.stories.size(); i2++) {
            if (flcVar.stories.get(i2).id == i) {
                return flcVar.stories.get(i2);
            }
        }
        return null;
    }

    public final void t0(long j, int i, TLRPC.Reaction reaction) {
        TL_stories.StoryItem t = t(i, j);
        if (t != null) {
            t.sent_reaction = reaction;
            int i2 = t.flags;
            if (reaction != null) {
                t.flags = i2 | 32768;
            } else {
                t.flags = i2 & (-32769);
            }
            s0(j, t, false);
        }
    }

    public final void u(ArrayList arrayList) {
        boolean z;
        k2d b2;
        int i = 0;
        while (i < arrayList.size()) {
            flc flcVar = (flc) arrayList.get(i);
            long n = gj3.n(flcVar.peer);
            if (n <= 0 || (b2 = mk7.w1(this.a).b2(Long.valueOf(n))) == null || N(b2)) {
                z = false;
            } else {
                arrayList.remove(i);
                i--;
                z = true;
            }
            int i2 = 0;
            while (i2 < flcVar.stories.size()) {
                if (flcVar.stories.get(i2) instanceof TL_stories.TL_storyItemDeleted) {
                    flcVar.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (!z && flcVar.stories.isEmpty() && !L(n)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
    }

    public final String v(int i, long j) {
        qfb b;
        lfb A = A(j, false);
        if (A == null || (b = A.b(i)) == null) {
            return null;
        }
        return b.b;
    }

    public final int w(long j) {
        flc x = x(j);
        if (x == null) {
            x = y(j);
        }
        return x != null ? Math.max(x.max_read_id, this.f.get(j, 0)) : this.f.get(j, 0);
    }

    public final flc x(long j) {
        return (flc) this.i.f(j);
    }

    public final flc y(long j) {
        flc flcVar;
        flc flcVar2;
        int i = this.a;
        if (j > 0) {
            l2d c2 = mk7.w1(i).c2(j);
            if (c2 != null && (flcVar2 = c2.stories) != null && !flcVar2.checkedExpired) {
                k(flcVar2);
            }
            if (c2 == null) {
                return null;
            }
            return c2.stories;
        }
        dxb P0 = mk7.w1(i).P0(-j);
        if (P0 != null && (flcVar = P0.stories) != null && !flcVar.checkedExpired) {
            k(flcVar);
        }
        if (P0 == null) {
            return null;
        }
        return P0.stories;
    }

    public final pfb z(int i, int i2, long j, boolean z) {
        byte b = 0;
        if (i == 0 && i2 > 0) {
            Long valueOf = Long.valueOf(j);
            HashMap hashMap = this.H;
            HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
            if (hashMap2 == null) {
                hashMap2 = new HashMap();
                hashMap.put(Long.valueOf(j), hashMap2);
            }
            HashMap hashMap3 = hashMap2;
            pfb pfbVar = (pfb) hashMap3.get(Integer.valueOf(i2));
            if (pfbVar != null || !z) {
                return pfbVar;
            }
            pfb pfbVar2 = new pfb(this.a, j, i, i2, new cfb(this, b));
            hashMap3.put(Integer.valueOf(i2), pfbVar2);
            return pfbVar2;
        }
        HashMap[] hashMapArr = this.G;
        if (hashMapArr[i] == null) {
            hashMapArr[i] = new HashMap();
        }
        pfb pfbVar3 = (pfb) hashMapArr[i].get(Long.valueOf(j));
        if (pfbVar3 != null || !z) {
            return pfbVar3;
        }
        if (i == 4) {
            HashMap hashMap4 = hashMapArr[i];
            Long valueOf2 = Long.valueOf(j);
            jfb jfbVar = new jfb(this.a, j, null, new cfb(this, b));
            hashMap4.put(valueOf2, jfbVar);
            return jfbVar;
        }
        HashMap hashMap5 = hashMapArr[i];
        Long valueOf3 = Long.valueOf(j);
        pfb pfbVar4 = new pfb(this.a, j, i, i2, new cfb(this, b));
        hashMap5.put(valueOf3, pfbVar4);
        return pfbVar4;
    }
}
