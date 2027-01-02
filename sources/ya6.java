// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import j$.util.Map;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class ya6 extends FrameLayout implements fq7 {
    public boolean H;
    public rw5 I;
    public int J;
    public boolean K;
    public long L;
    public final qg2 M;
    public boolean N;
    public float O;
    public float P;
    public long Q;
    public final int R;
    public j0c S;
    public gb6 T;
    public long U;
    public long V;
    public boolean W;
    public final View a;
    public ArrayList a0;
    public final FrameLayout b;
    public boolean b0;
    public final pv c;
    public final ka6 c0;
    public final h66 d;
    public w31 d0;
    public final zb e;
    public q31 e0;
    public final tve f;
    public u31 f0;
    public p31 g0;
    public final h66 h;
    public final ka6 h0;
    public ValueAnimator i0;
    public boolean j0;
    public final ka6 k0;
    public final jgf n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public ya6(Context context, v9b v9bVar, l9b l9bVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.J = -1;
        final byte b = 1;
        this.K = true;
        this.M = new qg2((byte) 21);
        int i = yhf.w0;
        this.R = i;
        this.a0 = new ArrayList();
        final y78 y78Var = (y78) this;
        this.c0 = new ka6(y78Var, b);
        byte b2 = 2;
        this.h0 = new ka6(y78Var, b2);
        final byte b3 = 0;
        this.j0 = false;
        this.k0 = new ka6(y78Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        pv pvVar = new pv((byte) 27, context, y78Var);
        this.c = pvVar;
        pvVar.setWillNotDraw(false);
        h66 h66Var = new h66(1, true);
        this.d = h66Var;
        pvVar.setLayoutManager(h66Var);
        zb zbVar = new zb(y78Var, pvVar, context, i, new qjf() { // from class: ga6
            @Override // qjf
            public final void a(Object obj, Object obj2) {
                byte b4 = b;
                int i2 = 0;
                y78 y78Var2 = y78Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = y78Var2.s;
                        while (i2 < arrayList2.size()) {
                            xa6 xa6Var = (xa6) arrayList2.get(i2);
                            int i3 = ua6.b;
                            zef M = zef.M(ua6.class);
                            M.H = xa6Var;
                            arrayList.add(M);
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = y78Var2.r;
                        gb6 gb6Var = y78Var2.T;
                        long m = gb6Var == null ? 0L : gb6Var.m();
                        y78Var2.L = m;
                        while (i2 < arrayList3.size()) {
                            wa6 wa6Var = (wa6) arrayList3.get(i2);
                            if (wa6Var.b || !wa6Var.e || wa6Var.g >= m) {
                                int i4 = qa6.b;
                                zef M2 = zef.M(qa6.class);
                                M2.H = wa6Var;
                                arrayList.add(M2);
                            }
                            i2++;
                        }
                        break;
                }
            }
        }, new e53(), (byte) 2);
        this.e = zbVar;
        pvVar.setAdapter(zbVar);
        zbVar.r = false;
        pvVar.setPadding(pm.M(8.0f), pm.M(7.5f), pm.M(8.0f), pm.M(7.5f));
        pvVar.setClipToPadding(false);
        addView(pvVar, f2i.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        pvVar.setOnItemClickListener(new ws(y78Var, l9bVar, v9bVar, b2));
        la6 la6Var = new la6(y78Var);
        la6Var.m = false;
        la6Var.C = false;
        q33 q33Var = q33.h;
        la6Var.o(q33Var);
        la6Var.n(280L);
        la6Var.D = (byte) 14;
        pvVar.setItemAnimator(la6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(eve.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new gz4(y78Var, (byte) 25));
        tve tveVar = new tve(context, null, (byte) 8);
        this.f = tveVar;
        tveVar.setWillNotDraw(false);
        h66 h66Var2 = new h66(0, false);
        this.h = h66Var2;
        tveVar.setLayoutManager(h66Var2);
        jgf jgfVar = new jgf(tveVar, context, i, 0, false, new qjf() { // from class: ga6
            @Override // qjf
            public final void a(Object obj, Object obj2) {
                byte b4 = b3;
                int i2 = 0;
                y78 y78Var2 = y78Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = y78Var2.s;
                        while (i2 < arrayList2.size()) {
                            xa6 xa6Var = (xa6) arrayList2.get(i2);
                            int i3 = ua6.b;
                            zef M = zef.M(ua6.class);
                            M.H = xa6Var;
                            arrayList.add(M);
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = y78Var2.r;
                        gb6 gb6Var = y78Var2.T;
                        long m = gb6Var == null ? 0L : gb6Var.m();
                        y78Var2.L = m;
                        while (i2 < arrayList3.size()) {
                            wa6 wa6Var = (wa6) arrayList3.get(i2);
                            if (wa6Var.b || !wa6Var.e || wa6Var.g >= m) {
                                int i4 = qa6.b;
                                zef M2 = zef.M(qa6.class);
                                M2.H = wa6Var;
                                arrayList.add(M2);
                            }
                            i2++;
                        }
                        break;
                }
            }
        }, null);
        this.n = jgfVar;
        tveVar.setAdapter(jgfVar);
        jgfVar.r = false;
        tveVar.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        tveVar.setClipToPadding(false);
        addView(tveVar, f2i.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        tveVar.setOnItemClickListener(new ha6(y78Var));
        ma6 ma6Var = new ma6();
        ma6Var.m = false;
        ma6Var.C = false;
        ma6Var.o(q33Var);
        ma6Var.n(350L);
        tveVar.setItemAnimator(ma6Var);
        t(false);
    }

    private long getDefaultPeerId() {
        ylc defaultSendAs = getDefaultSendAs();
        gb6 gb6Var = this.T;
        if (gb6Var != null && gb6Var.o()) {
            if (this.T.s == null ? false : !r1.messages_enabled) {
                return this.Q;
            }
        }
        return defaultSendAs == null ? yhf.h(this.R).e() : pth.n(defaultSendAs);
    }

    private int getListViewTop() {
        pv pvVar = this.c;
        int height = pvVar.getHeight();
        for (int i = 0; i < pvVar.getChildCount(); i++) {
            height = Math.min(pvVar.getChildAt(i).getTop(), height);
        }
        return pvVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return pm.X2(md6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.V)));
    }

    private String getStarsToastTitle() {
        return md6.M0(2131744439, null);
    }

    private int getTotalMyStars() {
        int i = (int) this.V;
        for (int i2 = 0; i2 < this.a0.size(); i2++) {
            if (((mwb) this.a0.get(i2)).my) {
                i = (int) (i + ((mwb) this.a0.get(i2)).stars);
            }
        }
        return i;
    }

    public final void a() {
        this.V = 0L;
        g(getDefaultPeerId());
        py7 py7Var = ((y78) this).m0.D1;
        oy7 oy7Var = py7Var.a;
        oy7Var.c(py7Var);
        oy7Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        wa6 wa6Var;
        ArrayList arrayList2;
        boolean z;
        byte b = 0;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 >= arrayList.size()) {
                i2 = -1;
                wa6Var = null;
                break;
            } else {
                if (((wa6) arrayList.get(i2)).a == i) {
                    wa6Var = (wa6) arrayList.get(i2);
                    break;
                }
                i2++;
            }
        }
        if (wa6Var != null) {
            if (wa6Var.a < 0 && wa6Var.e) {
                long j = wa6Var.g;
                if (j > 0) {
                    this.U -= j;
                    i();
                }
            }
            int i3 = 0;
            while (true) {
                arrayList2 = this.s;
                if (i3 >= arrayList2.size()) {
                    break;
                }
                if (((xa6) arrayList2.get(i3)).f.contains(wa6Var)) {
                    ((xa6) arrayList2.get(i3)).f.remove(wa6Var);
                    if (((xa6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((xa6) arrayList2.get(i3)).c();
                        l();
                    }
                } else {
                    i3++;
                }
            }
            z = false;
            arrayList.remove(i2);
            this.e.O(true);
            if (z) {
                ConnectionsManager.getInstance(this.R).getCurrentTime();
                Collections.sort(arrayList2, new ia6(this, b));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final ra6 c(int i) {
        ra6 ra6Var;
        wa6 wa6Var;
        int i2 = 0;
        while (true) {
            pv pvVar = this.c;
            if (i2 >= pvVar.getChildCount()) {
                return null;
            }
            View childAt = pvVar.getChildAt(i2);
            if ((childAt instanceof ra6) && (wa6Var = (ra6Var = (ra6) childAt).O) != null && wa6Var.a == i) {
                return ra6Var;
            }
            i2++;
        }
    }

    public final int d(long j) {
        return ((Integer) Map.-EL.getOrDefault(this.w, Long.valueOf(j), 0)).intValue();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.I2) {
            int i3 = 0;
            long longValue = ((Long) objArr[0]).longValue();
            TLObject tLObject = (TLObject) objArr[1];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (tLObject instanceof q4d) {
                q4d q4dVar = (q4d) tLObject;
                j0c j0cVar = this.S;
                if (j0cVar == null || j0cVar.id != longValue) {
                    return;
                }
                nwb nwbVar = q4dVar.message;
                int i4 = nwbVar.date;
                int i5 = nwbVar.id;
                boolean z = nwbVar.from_admin;
                long n = pth.n(nwbVar.from_id);
                nwb nwbVar2 = q4dVar.message;
                k(i4, i5, z, n, nwbVar2.message, nwbVar2.paid_message_stars, booleanValue);
                return;
            }
            if (tLObject instanceof n3d) {
                n3d n3dVar = (n3d) tLObject;
                j0c j0cVar2 = this.S;
                if (j0cVar2 == null || j0cVar2.id != longValue) {
                    return;
                }
                ArrayList<Integer> arrayList = n3dVar.messages;
                int size = arrayList.size();
                while (i3 < size) {
                    Integer num = arrayList.get(i3);
                    i3++;
                    b(num.intValue());
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.K) {
            return false;
        }
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= r()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pv pvVar = this.c;
        if (view != pvVar) {
            return super.drawChild(canvas, view, j);
        }
        if (pvVar.getAlpha() <= 0.0f) {
            return true;
        }
        float max = Math.max(0.0f, this.O - pvVar.getTop()) + pvVar.getY();
        canvas.saveLayerAlpha(pvVar.getX(), pvVar.getY(), pvVar.getX() + pvVar.getWidth(), pvVar.getY() + pvVar.getHeight(), jq7.d4, 31);
        canvas.save();
        canvas.translate(0.0f, Math.min((pvVar.getY() + pvVar.getHeight()) - max, getListViewTop()) * (1.0f - pvVar.getAlpha()));
        canvas.clipRect(0.0f, max, getWidth(), getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        RectF rectF = pm.P;
        rectF.set(0.0f, max, getWidth(), pm.M(12.0f) + max);
        qg2 qg2Var = this.M;
        qg2Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, (pvVar.getY() + pvVar.getHeight()) - pm.M(12.0f), getWidth(), pvVar.getHeight() + pvVar.getBottom());
        qg2Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        return drawChild;
    }

    public final boolean e() {
        j0c j0cVar;
        lwb lwbVar;
        if (getDefaultPeerId() < 0 && getDefaultPeerId() != this.Q) {
            return false;
        }
        long j = this.Q;
        int i = this.R;
        if (j >= 0) {
            return j == yhf.h(i).e();
        }
        gb6 gb6Var = this.T;
        if (gb6Var == null || (j0cVar = this.S) == null || j0cVar.id != gb6Var.j() || (lwbVar = this.T.s) == null || !lwbVar.creator) {
            return lc2.w(14, rd7.w1(i).O0(Long.valueOf(-this.Q)));
        }
        return true;
    }

    public final Integer f(Long l) {
        this.h0.run();
        this.V = l.longValue();
        w31 I = new d41(this.b, new e53()).I(R.raw.stars_topup, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        this.V = 0L;
        this.W = true;
        int n = n(new h1d(), l.longValue());
        gb6 gb6Var = this.T;
        long m = gb6Var != null ? gb6Var.m() : 0L;
        if (getDefaultPeerId() == this.Q && e()) {
            z = true;
        }
        return (l.longValue() >= m || z) ? Integer.valueOf(n) : Integer.valueOf(TLObject.FLAG_31);
    }

    public abstract void g(long j);

    public ylc getDefaultSendAs() {
        return null;
    }

    public int getListViewContentTop() {
        pv pvVar = this.c;
        int height = pvVar.getHeight();
        for (int i = 0; i < pvVar.getChildCount(); i++) {
            height = Math.min(pvVar.getChildAt(i).getTop(), height);
        }
        return height;
    }

    public int getMessagesCount() {
        return this.r.size();
    }

    public long getStarsCount() {
        return this.U + this.V;
    }

    public int getUnreadMessagesCount() {
        int i = 0;
        if (this.J < 0) {
            return 0;
        }
        gb6 gb6Var = this.T;
        long m = gb6Var == null ? 0L : gb6Var.m();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return i2;
            }
            wa6 wa6Var = (wa6) arrayList.get(i);
            int i3 = wa6Var.a;
            if (i3 >= 0 && i3 > this.J && (wa6Var.b || !wa6Var.e || wa6Var.g >= m)) {
                i2++;
            }
            i++;
        }
    }

    public abstract void h(int i, int i2, long j);

    public abstract void i();

    public final void j(boolean z) {
        this.h0.run();
        ArrayList arrayList = new ArrayList();
        if (this.a0 != null) {
            for (int i = 0; i < this.a0.size(); i++) {
                mwb mwbVar = (mwb) this.a0.get(i);
                wfc wfcVar = new wfc();
                wfcVar.anonymous = mwbVar.anonymous;
                wfcVar.my = mwbVar.my;
                wfcVar.count = (int) mwbVar.stars;
                wfcVar.peer_id = mwbVar.peer_id;
                arrayList.add(wfcVar);
            }
        }
        long e = yhf.h(this.R).e();
        ylc defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = pth.n(defaultSendAs);
        }
        d53 d53Var = new d53((byte) 1);
        fya fyaVar = new fya(getContext(), this.R, this.Q, null, null, arrayList, !z, true, e, d53Var);
        y78 y78Var = (y78) this;
        fyaVar.I1 = y78Var;
        fyaVar.K1 = new ha6(y78Var);
        fyaVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i, int i2, boolean z, long j, h1d h1dVar, long j2, boolean z2) {
        long j3;
        int i3;
        mwb mwbVar;
        xa6 xa6Var;
        Object[] objArr;
        Object[] objArr2 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 >= arrayList.size()) {
                int i5 = this.R;
                int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
                wa6 wa6Var = new wa6();
                wa6Var.d = i;
                wa6Var.b = z;
                wa6Var.c = j;
                wa6Var.f = h1dVar;
                wa6Var.g = j2;
                wa6Var.a = i2;
                wa6Var.e = TextUtils.isEmpty(h1dVar.text);
                int b = czh.b(i5, (int) wa6Var.g, 0);
                long j4 = wa6Var.g;
                long j5 = 0;
                ArrayList arrayList2 = this.s;
                if (j4 <= 0 || b <= 0 || currentTime - wa6Var.d > b) {
                    j3 = 0;
                } else {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList2.size()) {
                            j3 = j5;
                            xa6Var = null;
                            break;
                        }
                        j3 = j5;
                        if (((xa6) arrayList2.get(i6)).b == j) {
                            xa6Var = (xa6) arrayList2.get(i6);
                            break;
                        } else {
                            i6++;
                            j5 = j3;
                        }
                    }
                    if (xa6Var == null) {
                        xa6Var = new xa6();
                        ArrayList arrayList3 = new ArrayList();
                        xa6Var.f = arrayList3;
                        xa6Var.a = i5;
                        xa6Var.b = j;
                        arrayList3.add(wa6Var);
                        arrayList2.add(0, xa6Var);
                        objArr = true;
                    } else {
                        xa6Var.f.add(wa6Var);
                        this.f.n1();
                        objArr = false;
                    }
                    xa6Var.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new ia6(this, objArr2 == true ? 1 : 0));
                    if (!z2) {
                        this.n.O(true);
                    }
                    if (objArr != false) {
                        this.h.m0(0);
                    }
                }
                if (!z2 && wa6Var.e) {
                    long j6 = wa6Var.g;
                    if (j6 > j3) {
                        this.U += j6;
                        i();
                    }
                }
                if (wa6Var.a >= 0) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (wa6Var.a < ((wa6) arrayList.get(size)).a) {
                            i3 = size + 1;
                            break;
                        }
                    }
                }
                i3 = 0;
                arrayList.add(i3, wa6Var);
                if (!z2) {
                    if (arrayList.size() > 2000) {
                        arrayList.subList(2000, arrayList.size()).clear();
                    }
                    this.e.O(true);
                }
                if (i3 <= 0 && !z2 && (!this.c.canScrollVertically(1) || wa6Var.a < 0)) {
                    this.d.g1(0, pm.M(100.0f));
                    int i7 = wa6Var.a;
                    if (i7 > 0) {
                        this.J = i7;
                    }
                }
                invalidate();
                y78 y78Var = (y78) this;
                pm2 pm2Var = y78Var.m0.B1;
                if (pm2Var != null) {
                    pm2Var.setCount(y78Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && wa6Var.g > j3) {
                    int i8 = 0;
                    while (true) {
                        if (i8 >= this.a0.size()) {
                            mwbVar = null;
                            break;
                        } else {
                            if (pth.n(((mwb) this.a0.get(i8)).peer_id) == wa6Var.c) {
                                mwbVar = (mwb) this.a0.get(i8);
                                break;
                            }
                            i8++;
                        }
                    }
                    if (mwbVar == null) {
                        mwbVar = new mwb();
                        mwbVar.my = yhf.h(i5).e() == wa6Var.c;
                        mwbVar.peer_id = rd7.w1(i5).C1(wa6Var.c);
                        mwbVar.stars = j3;
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            if (((xa6) arrayList2.get(i9)).b == wa6Var.c) {
                                ((xa6) arrayList2.get(i9)).b();
                                mwbVar.stars += ((xa6) arrayList2.get(i9)).d;
                            }
                        }
                        this.a0.add(mwbVar);
                    }
                    long j7 = mwbVar.stars;
                    long j8 = wa6Var.g;
                    long j9 = j7 + j8;
                    mwbVar.stars = j9;
                    h((int) j9, (int) j8, wa6Var.c);
                }
                s();
                if (z2) {
                    ka6 ka6Var = this.k0;
                    pm.r(ka6Var);
                    pm.i3(ka6Var, 100L);
                }
                gb6 gb6Var = this.T;
                if (gb6Var != null) {
                    gb6Var.O = arrayList;
                    gb6Var.P = arrayList2;
                    return;
                }
                return;
            }
            if (((wa6) arrayList.get(i4)).a == i2) {
                return;
            } else {
                i4++;
            }
        }
    }

    public final void l() {
        int i;
        rw5 rw5Var = this.I;
        if (rw5Var != null) {
            pm.r(rw5Var);
            this.I = null;
        }
        int currentTime = ConnectionsManager.getInstance(this.R).getCurrentTime();
        ArrayList arrayList = this.s;
        int size = arrayList.size();
        int i2 = 0;
        long j = Long.MAX_VALUE;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            xa6 xa6Var = (xa6) obj;
            ArrayList arrayList2 = xa6Var.f;
            int size2 = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                wa6 wa6Var = (wa6) obj2;
                long j2 = wa6Var.g;
                if (j2 > 0) {
                    i = currentTime;
                    i3 = Math.max(i3, czh.b(xa6Var.a, (int) j2, 0) + wa6Var.d);
                } else {
                    i = currentTime;
                }
                currentTime = i;
            }
            j = Math.min(j, Math.max(0, i3 - r18) * 1000);
            currentTime = currentTime;
        }
        if (j >= Long.MAX_VALUE) {
            return;
        }
        rw5 rw5Var2 = new rw5(this, (byte) 9);
        this.I = rw5Var2;
        pm.i3(rw5Var2, j);
    }

    public final int m(final long j, final h1d h1dVar, final long j2) {
        int i;
        boolean z;
        mwb mwbVar;
        int i2 = this.R;
        final int i3 = yhf.h(i2).i();
        final zke zkeVar = new zke();
        zkeVar.call = this.S;
        zkeVar.message = h1dVar;
        if (j2 > 0) {
            zkeVar.flags |= 1;
            zkeVar.allow_paid_stars = j2;
        }
        zkeVar.random_id = Utilities.b.nextLong();
        zkeVar.send_as = rd7.w1(i2).n1(j);
        ConnectionsManager.getInstance(yhf.w0).sendRequest(zkeVar, new RequestDelegate() { // from class: ja6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                boolean z2 = tLObject instanceof k8d;
                ya6 ya6Var = ya6.this;
                int i4 = i3;
                if (!z2) {
                    if (bvbVar != null) {
                        pm.h3(new yb2(ya6Var, i4, bvbVar, j2, j, h1dVar));
                        return;
                    }
                    return;
                }
                k8d k8dVar = (k8d) tLObject;
                ArrayList A0 = rd7.A0(k8dVar, z4d.class);
                int size = A0.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = A0.get(i5);
                    i5++;
                    z4d z4dVar = (z4d) obj;
                    if (zkeVar.random_id == z4dVar.random_id) {
                        int i6 = z4dVar.id;
                        ArrayList arrayList = ya6Var.r;
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size2) {
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                wa6 wa6Var = (wa6) obj2;
                                if (wa6Var.a == i4) {
                                    wa6Var.a = i6;
                                    break;
                                }
                            }
                        }
                    }
                }
                rd7.w1(ya6Var.R).d4(k8dVar, false);
            }
        });
        if (this.a0 != null && j2 > 0) {
            int i4 = 0;
            while (true) {
                if (i4 >= this.a0.size()) {
                    mwbVar = null;
                    break;
                }
                if (((mwb) this.a0.get(i4)).my) {
                    mwbVar = (mwb) this.a0.get(i4);
                    break;
                }
                i4++;
            }
            if (mwbVar != null) {
                mwbVar.stars += j2;
            } else {
                mwb mwbVar2 = new mwb();
                mwbVar2.my = true;
                mwbVar2.anonymous = false;
                mwbVar2.peer_id = rd7.w1(i2).C1(j);
                mwbVar2.stars = j2;
                this.a0.add(mwbVar2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(yhf.w0).getCurrentTime();
        if (j == this.Q || e()) {
            i = i3;
            z = true;
        } else {
            i = i3;
            z = false;
        }
        k(currentTime, i, z, j, h1dVar, j2, false);
        int i5 = i;
        p(false, true);
        return i5;
    }

    public final int n(h1d h1dVar, long j) {
        return m(getDefaultPeerId(), h1dVar, j);
    }

    public final void o() {
        w31 w31Var = this.d0;
        ka6 ka6Var = this.h0;
        byte b = 0;
        if (w31Var == null || !w31Var.m) {
            e53 e53Var = new e53();
            q31 q31Var = new q31(getContext(), e53Var);
            this.e0 = q31Var;
            q31Var.a.f(R.raw.stars_topup, 32, 32, null);
            this.e0.b.setText(getStarsToastTitle());
            u31 u31Var = new u31(e53Var, getContext(), true, false);
            this.f0 = u31Var;
            u31Var.e(md6.M0(2131744437, null));
            this.f0.b = new ka6((y78) this, b);
            p31 p31Var = new p31(getContext(), e53Var);
            this.g0 = p31Var;
            p31Var.b = 5000L;
            p31Var.setColor(eve.u0(eve.pj, e53Var));
            this.f0.addView(this.g0, f2i.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.f0.e.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(30.0f), pm.M(8.0f));
            this.e0.setButton(this.f0);
            w31 f = w31.f(this.b, this.e0, -1);
            this.d0 = f;
            f.s = false;
            f.k(true);
            this.d0.w = ka6Var;
        }
        this.V++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.V, getDefaultPeerId());
        this.e0.b.setText(getStarsToastTitle());
        this.e0.c.setText(getStarsToastSubtitle());
        this.g0.b = 5000L;
        pm.r(ka6Var);
        pm.i3(ka6Var, 5000L);
        long j = this.V;
        py7 py7Var = ((y78) this).m0.D1;
        oy7 oy7Var = py7Var.a;
        oy7Var.c(py7Var);
        if (oy7Var.s) {
            oy7Var.s = false;
            oy7Var.a(1.0f, null);
        }
        ArrayList arrayList = oy7Var.e;
        while (arrayList.size() > 4) {
            ((n39) arrayList.remove(0)).y(true);
        }
        int[] iArr = oy7Var.f;
        n39 n39Var = new n39(iArr[Utilities.c.nextInt(iArr.length)], pm.M(70.0f), pm.M(70.0f));
        n39Var.N(oy7Var);
        n39Var.F(true);
        n39Var.G(0);
        n39Var.start();
        arrayList.add(n39Var);
        oy7Var.invalidate();
        wo woVar = oy7Var.c;
        woVar.a();
        woVar.t("+".concat(md6.E(j, ',')), true, true);
        my7 my7Var = oy7Var.d;
        pm.r(my7Var);
        pm.i3(my7Var, 1500L);
        py7Var.getLocationInWindow(py7Var.J);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - py7Var.H;
        float f2 = py7Var.I;
        if (j2 < 100) {
            py7Var.I = f2 + 0.5f;
        } else {
            py7Var.I = Utilities.i(1.0f - ((j2 - 100) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.b0((py7Var.getWidth() / 2.0f) + r0[0], (py7Var.getHeight() / 2.0f) + r0[1], Utilities.i(py7Var.I, 0.9f, 0.3f));
            py7Var.I = 0.0f;
            py7Var.H = currentTimeMillis;
        }
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.S != null) {
            ka6 ka6Var = this.c0;
            pm.r(ka6Var);
            pm.h3(ka6Var);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.S != null) {
            pm.r(this.c0);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= r()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= r()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public abstract void p(boolean z, boolean z2);

    public final boolean q(long j, j0c j0cVar) {
        boolean z;
        j0c j0cVar2 = this.S;
        if ((j0cVar2 == null ? 0L : j0cVar2.id) != (j0cVar != null ? j0cVar.id : 0L)) {
            this.r.clear();
            z = true;
            this.e.O(true);
        } else {
            z = false;
        }
        j0c j0cVar3 = this.S;
        int i = jq7.I2;
        int i2 = this.R;
        if (j0cVar3 != null) {
            jq7.f(i2).n(this, i);
        }
        this.Q = j;
        this.S = j0cVar;
        if (j0cVar != null) {
            jq7.f(i2).b(this, i);
        }
        if (z) {
            this.h0.run();
            ka6 ka6Var = this.c0;
            if (j0cVar == null) {
                pm.r(ka6Var);
                return z;
            }
            ka6Var.run();
        }
        return z;
    }

    public final float r() {
        return Math.max(Math.max(0.0f, this.O - r0.getTop()), getListViewContentTop()) + this.c.getY();
    }

    public final void s() {
        va6 va6Var;
        xa6 xa6Var;
        ra6 ra6Var;
        wa6 wa6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a0;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new ia6((byte) 1));
        int size = arrayList.size();
        int i = 0;
        int i2 = TLObject.FLAG_31;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            mwb mwbVar = (mwb) obj;
            int i5 = (int) mwbVar.stars;
            if (i5 != i2) {
                i3++;
                i2 = i5;
            }
            if (i3 > 3) {
                break;
            } else {
                hashMap.put(Long.valueOf(pth.n(mwbVar.peer_id)), Integer.valueOf(i3));
            }
        }
        int i6 = 0;
        while (true) {
            pv pvVar = this.c;
            if (i6 >= pvVar.getChildCount()) {
                break;
            }
            View childAt = pvVar.getChildAt(i6);
            if ((childAt instanceof ra6) && (wa6Var = (ra6Var = (ra6) childAt).O) != null) {
                int d = d(wa6Var.c);
                wa6 wa6Var2 = ra6Var.O;
                if (d != wa6Var2.h) {
                    wa6Var2.h = d;
                    ra6Var.set(wa6Var2);
                }
            }
            i6++;
        }
        int i7 = 0;
        while (true) {
            ArrayList arrayList3 = this.r;
            if (i7 >= arrayList3.size()) {
                break;
            }
            wa6 wa6Var3 = (wa6) arrayList3.get(i7);
            int d2 = d(wa6Var3.c);
            if (d2 != wa6Var3.h) {
                wa6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            tve tveVar = this.f;
            if (i8 >= tveVar.getChildCount()) {
                break;
            }
            View childAt2 = tveVar.getChildAt(i8);
            if ((childAt2 instanceof va6) && (xa6Var = (va6Var = (va6) childAt2).f) != null) {
                int d3 = d(xa6Var.b);
                xa6 xa6Var2 = va6Var.f;
                if (d3 != xa6Var2.e) {
                    xa6Var2.e = d3;
                    va6Var.set(xa6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i >= arrayList4.size()) {
                return;
            }
            xa6 xa6Var3 = (xa6) arrayList4.get(i);
            int d4 = d(xa6Var3.b);
            if (d4 != xa6Var3.e) {
                xa6Var3.e = d4;
            }
            i++;
        }
    }

    public void setAllowTouches(boolean z) {
        this.K = z;
    }

    public void setLivePlayer(gb6 gb6Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        byte b = 0;
        boolean z = this.T == null;
        this.T = gb6Var;
        if (!z || gb6Var == null || (arrayList = gb6Var.O) == null || (arrayList2 = gb6Var.P) == null || arrayList == (arrayList3 = this.r) || arrayList2 == (arrayList4 = this.s) || !arrayList3.isEmpty() || !arrayList4.isEmpty()) {
            return;
        }
        arrayList3.addAll(gb6Var.O);
        arrayList4.addAll(gb6Var.P);
        this.e.O(true);
        ConnectionsManager.getInstance(this.R).getCurrentTime();
        Collections.sort(arrayList4, new ia6(this, b));
        this.n.O(true);
        t(false);
    }

    public final void t(boolean z) {
        ArrayList arrayList = this.s;
        if (z && this.N == (!arrayList.isEmpty())) {
            return;
        }
        boolean isEmpty = arrayList.isEmpty();
        this.N = !isEmpty;
        tve tveVar = this.f;
        pv pvVar = this.c;
        if (z) {
            ViewPropertyAnimator translationY = pvVar.animate().translationY(this.N ? 0.0f : pm.M(35.0f));
            q33 q33Var = q33.h;
            translationY.setInterpolator(q33Var).setUpdateListener(new x46(this, (byte) 3)).setDuration(420L).start();
            tveVar.animate().translationY(this.N ? 0.0f : pm.M(35.0f)).alpha(this.N ? 1.0f : 0.0f).setInterpolator(q33Var).setDuration(420L).start();
            return;
        }
        pvVar.setTranslationY(!isEmpty ? 0.0f : pm.M(35.0f));
        tveVar.setTranslationY(this.N ? 0.0f : pm.M(35.0f));
        tveVar.setAlpha(this.N ? 1.0f : 0.0f);
        invalidate();
    }
}
