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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w49 extends FrameLayout {
    public u49 H;
    public v49 I;
    public v49 J;
    public t49 K;
    public final ArrayList L;
    public final ArrayList M;
    public n47 N;
    public final ave O;
    public int a;
    public final int b;
    public final n57 c;
    public final zpc d;
    public final b78 e;
    public final r49 f;
    public final fh4 h;
    public final ArrayList n;
    public final LongSparseArray r;
    public String s;
    public boolean w;
    public boolean x;
    public boolean y;

    public w49(Context context, ave aveVar, int i, n57 n57Var, aqc aqcVar, boolean z) {
        super(context);
        this.n = new ArrayList();
        this.r = new LongSparseArray();
        byte b = 1;
        this.y = true;
        ArrayList arrayList = new ArrayList();
        this.L = arrayList;
        this.M = new ArrayList();
        this.b = i;
        this.c = n57Var;
        zpc zpcVar = aqcVar == null ? null : aqcVar.reaction;
        this.d = zpcVar;
        this.O = aveVar;
        byte b2 = 6;
        this.a = aqcVar == null ? 6 : aqcVar.count;
        b78 b78Var = new b78(this, context, aveVar, b);
        this.e = b78Var;
        h66 h66Var = new h66();
        b78Var.setLayoutManager(h66Var);
        if (Build.VERSION.SDK_INT >= 29) {
            b78Var.setVerticalScrollbarThumbDrawable(new ColorDrawable(eve.v0(null, eve.c6, false)));
        }
        r49 r49Var = new r49(this, i, context, aveVar, z);
        this.f = r49Var;
        b78Var.setAdapter(r49Var);
        b78Var.setOnItemClickListener(new k09(this, b));
        b78Var.setOnItemLongClickListener(new jx8(this, b2));
        b78Var.l(new tj1(this, h66Var, (byte) 11));
        b78Var.setVerticalScrollBarEnabled(true);
        b78Var.setAlpha(0.0f);
        addView(b78Var, f2i.c(-1.0f, -1));
        fh4 fh4Var = new fh4(this, context, aveVar);
        this.h = fh4Var;
        fh4Var.e(eve.A8, eve.c6, -1);
        fh4Var.setIsSingleCell(true);
        fh4Var.setItemsCount(this.a);
        addView(fh4Var, f2i.c(-1.0f, -1));
        if (zpcVar != null && (zpcVar instanceof dqc) && !rd7.w1(i).R3()) {
            arrayList.clear();
            arrayList.add(a69.e(zpcVar));
            e();
        }
        fh4Var.setViewType(arrayList.isEmpty() ? 16 : 23);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLoadCount() {
        return this.d == null ? 100 : 50;
    }

    public final /* synthetic */ void b(TLObject tLObject) {
        ArrayList arrayList;
        if (!(tLObject instanceof snd)) {
            this.w = false;
            return;
        }
        snd sndVar = (snd) tLObject;
        int i = this.b;
        rd7.w1(i).o4(sndVar.users, false);
        rd7.w1(i).h4(sndVar.chats, false);
        HashSet hashSet = new HashSet();
        int i2 = 0;
        while (true) {
            int size = sndVar.reactions.size();
            arrayList = this.n;
            if (i2 >= size) {
                break;
            }
            arrayList.add(sndVar.reactions.get(i2));
            long G1 = n57.G1(sndVar.reactions.get(i2).peer_id);
            LongSparseArray longSparseArray = this.r;
            ArrayList arrayList2 = (ArrayList) longSparseArray.get(G1);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            int i3 = 0;
            while (i3 < arrayList2.size()) {
                if (((lfc) arrayList2.get(i3)).reaction == null) {
                    arrayList2.remove(i3);
                    i3--;
                }
                i3++;
            }
            a69 e = a69.e(sndVar.reactions.get(i2).reaction);
            if (e.g != 0) {
                hashSet.add(e);
            }
            arrayList2.add(sndVar.reactions.get(i2));
            longSparseArray.put(G1, arrayList2);
            i2++;
        }
        if (this.d == null) {
            ArrayList arrayList3 = this.L;
            arrayList3.clear();
            arrayList3.addAll(hashSet);
            e();
        }
        Collections.sort(arrayList, Comparator$-CC.comparingInt(new vn((byte) 12)));
        this.f.f();
        if (!this.x) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.setInterpolator(q33.f);
            duration.addUpdateListener(new ds8(this, (byte) 10));
            duration.addListener(new yp8((Object) this, (byte) 7));
            duration.start();
            f();
            this.x = true;
        }
        String str = sndVar.next_offset;
        this.s = str;
        if (str == null) {
            this.y = false;
        }
        this.w = false;
    }

    public final void c() {
        this.w = true;
        int i = this.b;
        rd7 w1 = rd7.w1(i);
        cbe cbeVar = new cbe();
        n57 n57Var = this.c;
        cbeVar.peer = w1.n1(n57.E0(n57Var.k));
        cbeVar.id = n57Var.j1();
        cbeVar.limit = getLoadCount();
        cbeVar.reaction = this.d;
        cbeVar.offset = this.s;
        ConnectionsManager.getInstance(i).sendRequest(cbeVar, new df5(this, (byte) 23), 64);
    }

    public final void d(List list) {
        ArrayList arrayList = this.n;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                m49 m49Var = (m49) it.next();
                TLObject tLObject = m49Var.a;
                if (m49Var.c > 0) {
                    int i = 0;
                    while (true) {
                        if (i < arrayList.size()) {
                            lfc lfcVar = (lfc) arrayList.get(i);
                            if (lfcVar != null && lfcVar.date <= 0 && n57.G1(lfcVar.peer_id) == m49Var.b) {
                                lfcVar.date = m49Var.c;
                                lfcVar.dateIsSeen = true;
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
            m49 m49Var2 = (m49) it2.next();
            long j = m49Var2.b;
            TLObject tLObject2 = m49Var2.a;
            LongSparseArray longSparseArray = this.r;
            if (((ArrayList) longSparseArray.get(j)) == null) {
                mfc mfcVar = new mfc();
                mfcVar.reaction = null;
                if (tLObject2 instanceof w8d) {
                    umc umcVar = new umc();
                    mfcVar.peer_id = umcVar;
                    umcVar.user_id = ((w8d) tLObject2).id;
                } else if (tLObject2 instanceof jlb) {
                    smc smcVar = new smc();
                    mfcVar.peer_id = smcVar;
                    smcVar.chat_id = ((jlb) tLObject2).id;
                }
                mfcVar.date = m49Var2.c;
                mfcVar.dateIsSeen = true;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(mfcVar);
                longSparseArray.put(n57.G1(mfcVar.peer_id), arrayList3);
                arrayList2.add(mfcVar);
            }
        }
        arrayList.isEmpty();
        arrayList.addAll(arrayList2);
        Collections.sort(arrayList, Comparator$-CC.comparingInt(new vn((byte) 11)));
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
            a5c n1 = n57.n1(en.e(i, ((a69) arrayList3.get(i2)).g));
            if (n1 != null && !hashSet.contains(Long.valueOf(n1.id))) {
                arrayList2.add(n1);
                hashSet.add(Long.valueOf(n1.id));
            }
            i2++;
        }
        if (rd7.w1(i).R3()) {
            return;
        }
        arrayList.addAll(arrayList2);
        n47 n47Var = new n47(this.b, 1, this.O, getContext(), arrayList2);
        this.N = n47Var;
        n47Var.O = false;
    }

    public final void f() {
        if (this.H != null) {
            int size = this.n.size();
            if (size == 0) {
                size = this.a;
            }
            int M = pm.M(size * 50);
            n47 n47Var = this.N;
            if (n47Var != null) {
                M = s98.u(8.0f, n47Var.getMeasuredHeight(), M);
            }
            b78 b78Var = this.e;
            if (b78Var.getMeasuredHeight() != 0) {
                M = Math.min(b78Var.getMeasuredHeight(), M);
            }
            this.H.e(this, M);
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
