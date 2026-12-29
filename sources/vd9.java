// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vd9 extends FrameLayout {
    public td9 H;
    public ud9 I;
    public ud9 J;
    public sd9 K;
    public final ArrayList L;
    public final ArrayList M;
    public za7 N;
    public final ule O;
    public int a;
    public final int b;
    public final dc7 c;
    public final TLRPC.Reaction d;
    public final nd9 e;
    public final od9 f;
    public final qd9 h;
    public final ArrayList n;
    public final LongSparseArray r;
    public String s;
    public boolean w;
    public boolean x;
    public boolean y;

    public vd9(Context context, ule uleVar, int i, dc7 dc7Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(context);
        this.n = new ArrayList();
        this.r = new LongSparseArray();
        byte b = 1;
        this.y = true;
        ArrayList arrayList = new ArrayList();
        this.L = arrayList;
        this.M = new ArrayList();
        this.b = i;
        this.c = dc7Var;
        TLRPC.Reaction reaction = reactionCount == null ? null : reactionCount.reaction;
        this.d = reaction;
        this.O = uleVar;
        this.a = reactionCount == null ? 6 : reactionCount.count;
        nd9 nd9Var = new nd9(this, context, uleVar);
        this.e = nd9Var;
        xb6 xb6Var = new xb6();
        nd9Var.setLayoutManager(xb6Var);
        if (Build.VERSION.SDK_INT >= 29) {
            nd9Var.setVerticalScrollbarThumbDrawable(new ColorDrawable(yle.v0(null, yle.c6, false)));
        }
        od9 od9Var = new od9(this, i, context, uleVar, z);
        this.f = od9Var;
        nd9Var.setAdapter(od9Var);
        nd9Var.setOnItemClickListener(new c99(this, b));
        nd9Var.setOnItemLongClickListener(new o79((Object) this, (byte) 4));
        nd9Var.l(new pd9(this, xb6Var));
        nd9Var.setVerticalScrollBarEnabled(true);
        nd9Var.setAlpha(0.0f);
        addView(nd9Var, euh.c(-1.0f, -1));
        qd9 qd9Var = new qd9(this, context, uleVar);
        this.h = qd9Var;
        qd9Var.e(yle.A8, yle.c6, -1);
        qd9Var.setIsSingleCell(true);
        qd9Var.setItemsCount(this.a);
        addView(qd9Var, euh.c(-1.0f, -1));
        if (reaction != null && (reaction instanceof TLRPC.TL_reactionCustomEmoji) && !mk7.w1(i).R3()) {
            arrayList.clear();
            arrayList.add(af9.e(reaction));
            e();
        }
        qd9Var.setViewType(arrayList.isEmpty() ? 16 : 23);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLoadCount() {
        return this.d == null ? 100 : 50;
    }

    public final /* synthetic */ void b(TLObject tLObject) {
        ArrayList arrayList;
        if (!(tLObject instanceof gfd)) {
            this.w = false;
            return;
        }
        gfd gfdVar = (gfd) tLObject;
        int i = this.b;
        mk7.w1(i).o4(gfdVar.users, false);
        mk7.w1(i).h4(gfdVar.chats, false);
        HashSet hashSet = new HashSet();
        int i2 = 0;
        while (true) {
            int size = gfdVar.reactions.size();
            arrayList = this.n;
            if (i2 >= size) {
                break;
            }
            arrayList.add(gfdVar.reactions.get(i2));
            long G1 = dc7.G1(gfdVar.reactions.get(i2).peer_id);
            LongSparseArray longSparseArray = this.r;
            ArrayList arrayList2 = (ArrayList) longSparseArray.get(G1);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            int i3 = 0;
            while (i3 < arrayList2.size()) {
                if (((cic) arrayList2.get(i3)).reaction == null) {
                    arrayList2.remove(i3);
                    i3--;
                }
                i3++;
            }
            af9 e = af9.e(gfdVar.reactions.get(i2).reaction);
            if (e.g != 0) {
                hashSet.add(e);
            }
            arrayList2.add(gfdVar.reactions.get(i2));
            longSparseArray.put(G1, arrayList2);
            i2++;
        }
        if (this.d == null) {
            ArrayList arrayList3 = this.L;
            arrayList3.clear();
            arrayList3.addAll(hashSet);
            e();
        }
        Collections.sort(arrayList, Comparator$-CC.comparingInt(new tn((byte) 12)));
        this.f.f();
        if (!this.x) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.setInterpolator(i63.f);
            duration.addUpdateListener(new h09(this, (byte) 10));
            duration.addListener(new by8((Object) this, (byte) 7));
            duration.start();
            f();
            this.x = true;
        }
        String str = gfdVar.next_offset;
        this.s = str;
        if (str == null) {
            this.y = false;
        }
        this.w = false;
    }

    public final void c() {
        this.w = true;
        int i = this.b;
        mk7 w1 = mk7.w1(i);
        w1e w1eVar = new w1e();
        dc7 dc7Var = this.c;
        w1eVar.peer = w1.n1(dc7.E0(dc7Var.k));
        w1eVar.id = dc7Var.j1();
        w1eVar.limit = getLoadCount();
        w1eVar.reaction = this.d;
        w1eVar.offset = this.s;
        ConnectionsManager.getInstance(i).sendRequest(w1eVar, new yj5(this, (byte) 23), 64);
    }

    public final void d(List list) {
        ArrayList arrayList = this.n;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                id9 id9Var = (id9) it.next();
                TLObject tLObject = id9Var.a;
                if (id9Var.c > 0) {
                    int i = 0;
                    while (true) {
                        if (i < arrayList.size()) {
                            cic cicVar = (cic) arrayList.get(i);
                            if (cicVar != null && cicVar.date <= 0 && dc7.G1(cicVar.peer_id) == id9Var.b) {
                                cicVar.date = id9Var.c;
                                cicVar.dateIsSeen = true;
                                break;
                            }
                            i++;
                        } else {
                            break;
                        }
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            id9 id9Var2 = (id9) it2.next();
            long j = id9Var2.b;
            TLObject tLObject2 = id9Var2.a;
            LongSparseArray longSparseArray = this.r;
            if (((ArrayList) longSparseArray.get(j)) == null) {
                dic dicVar = new dic();
                dicVar.reaction = null;
                if (tLObject2 instanceof k2d) {
                    llc llcVar = new llc();
                    dicVar.peer_id = llcVar;
                    llcVar.user_id = ((k2d) tLObject2).id;
                } else if (tLObject2 instanceof bxb) {
                    jlc jlcVar = new jlc();
                    dicVar.peer_id = jlcVar;
                    jlcVar.chat_id = ((bxb) tLObject2).id;
                }
                dicVar.date = id9Var2.c;
                dicVar.dateIsSeen = true;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(dicVar);
                longSparseArray.put(dc7.G1(dicVar.peer_id), arrayList3);
                arrayList2.add(dicVar);
            }
        }
        arrayList.isEmpty();
        arrayList.addAll(arrayList2);
        Collections.sort(arrayList, Comparator$-CC.comparingInt(new tn((byte) 11)));
        this.f.f();
        f();
    }

    public final void e() {
        int i;
        ArrayList arrayList = this.M;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        int i2 = 0;
        while (true) {
            ArrayList arrayList3 = this.L;
            int size = arrayList3.size();
            i = this.b;
            if (i2 >= size) {
                break;
            }
            oac n1 = dc7.n1(cn.e(i, ((af9) arrayList3.get(i2)).g));
            if (n1 != null && !hashSet.contains(Long.valueOf(n1.id))) {
                arrayList2.add(n1);
                hashSet.add(Long.valueOf(n1.id));
            }
            i2++;
        }
        if (mk7.w1(i).R3()) {
            return;
        }
        arrayList.addAll(arrayList2);
        za7 za7Var = new za7(this.b, 1, this.O, getContext(), arrayList2);
        this.N = za7Var;
        za7Var.O = false;
    }

    public final void f() {
        if (this.H != null) {
            int size = this.n.size();
            if (size == 0) {
                size = this.a;
            }
            int M = nm.M(size * 50);
            za7 za7Var = this.N;
            if (za7Var != null) {
                M = y69.v(8.0f, za7Var.getMeasuredHeight(), M);
            }
            nd9 nd9Var = this.e;
            if (nd9Var.getMeasuredHeight() != 0) {
                M = Math.min(nd9Var.getMeasuredHeight(), M);
            }
            this.H.i(this, M);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.x || this.w) {
            return;
        }
        c();
    }

    public void setPredictiveCount(int i) {
        this.a = i;
        this.h.setItemsCount(i);
    }
}
