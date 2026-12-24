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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_phone_sendGroupCallMessage;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public abstract class xm6 extends FrameLayout implements f38 {
    public boolean H;
    public u46 I;
    public int J;
    public boolean K;
    public long L;
    public final b73 M;
    public boolean N;
    public float O;
    public float P;
    public long Q;
    public final int R;
    public TLRPC.InputGroupCall S;
    public fn6 T;
    public long U;
    public long V;
    public boolean W;
    public final View a;
    public ArrayList a0;
    public final FrameLayout b;
    public boolean b0;
    public final ew c;
    public final hm6 c0;
    public final di6 d;
    public w51 d0;
    public final zb e;
    public q51 e0;
    public final b9c f;
    public u51 f0;
    public p51 g0;
    public final di6 h;
    public final hm6 h0;
    public ValueAnimator i0;
    public boolean j0;
    public final hm6 k0;
    public final suc n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public xm6(Context context, lwb lwbVar, awb awbVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.J = -1;
        final byte b = 1;
        this.K = true;
        this.M = new b73((byte) 13);
        int i = hwc.w0;
        this.R = i;
        this.a0 = new ArrayList();
        final yl8 yl8Var = (yl8) this;
        this.c0 = new hm6(yl8Var, b);
        byte b2 = 2;
        this.h0 = new hm6(yl8Var, b2);
        final byte b3 = 0;
        this.j0 = false;
        this.k0 = new hm6(yl8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        ew ewVar = new ew((byte) 25, context, (Object) yl8Var);
        this.c = ewVar;
        ewVar.setWillNotDraw(false);
        di6 di6Var = new di6(1, true);
        this.d = di6Var;
        ewVar.setLayoutManager(di6Var);
        zb zbVar = new zb(yl8Var, ewVar, context, i, new dyc() { // from class: fm6
            @Override // dyc
            public final void a(Object obj, Object obj2) {
                byte b4 = b3;
                int i2 = 0;
                yl8 yl8Var2 = yl8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = yl8Var2.r;
                        fn6 fn6Var = yl8Var2.T;
                        long m = fn6Var == null ? 0L : fn6Var.m();
                        yl8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            vm6 vm6Var = (vm6) arrayList2.get(i2);
                            if (vm6Var.b || !vm6Var.e || vm6Var.g >= m) {
                                int i3 = pm6.b;
                                htc M = htc.M(pm6.class);
                                M.H = vm6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = yl8Var2.s;
                        while (i2 < arrayList3.size()) {
                            wm6 wm6Var = (wm6) arrayList3.get(i2);
                            int i4 = tm6.b;
                            htc M2 = htc.M(tm6.class);
                            M2.H = wm6Var;
                            arrayList.add(M2);
                            i2++;
                        }
                        break;
                }
            }
        }, new cb3(), (byte) 2);
        this.e = zbVar;
        ewVar.setAdapter(zbVar);
        zbVar.r = false;
        ewVar.setPadding(cn.M(8.0f), cn.M(7.5f), cn.M(8.0f), cn.M(7.5f));
        ewVar.setClipToPadding(false);
        addView(ewVar, mgf.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        ewVar.setOnItemClickListener(new kt(yl8Var, awbVar, lwbVar, b2));
        km6 km6Var = new km6(yl8Var);
        km6Var.m = false;
        km6Var.C = false;
        m93 m93Var = m93.h;
        km6Var.o(m93Var);
        km6Var.n(280L);
        km6Var.D = (byte) 14;
        ewVar.setItemAnimator(km6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(l8c.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new e95(yl8Var, (byte) 24));
        b9c b9cVar = new b9c(context, null, (byte) 8);
        this.f = b9cVar;
        b9cVar.setWillNotDraw(false);
        di6 di6Var2 = new di6(0, false);
        this.h = di6Var2;
        b9cVar.setLayoutManager(di6Var2);
        suc sucVar = new suc(b9cVar, context, i, 0, false, new dyc() { // from class: fm6
            @Override // dyc
            public final void a(Object obj, Object obj2) {
                byte b4 = b;
                int i2 = 0;
                yl8 yl8Var2 = yl8Var;
                ArrayList arrayList = (ArrayList) obj;
                switch (b4) {
                    case 0:
                        ArrayList arrayList2 = yl8Var2.r;
                        fn6 fn6Var = yl8Var2.T;
                        long m = fn6Var == null ? 0L : fn6Var.m();
                        yl8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            vm6 vm6Var = (vm6) arrayList2.get(i2);
                            if (vm6Var.b || !vm6Var.e || vm6Var.g >= m) {
                                int i3 = pm6.b;
                                htc M = htc.M(pm6.class);
                                M.H = vm6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = yl8Var2.s;
                        while (i2 < arrayList3.size()) {
                            wm6 wm6Var = (wm6) arrayList3.get(i2);
                            int i4 = tm6.b;
                            htc M2 = htc.M(tm6.class);
                            M2.H = wm6Var;
                            arrayList.add(M2);
                            i2++;
                        }
                        break;
                }
            }
        }, null);
        this.n = sucVar;
        b9cVar.setAdapter(sucVar);
        sucVar.r = false;
        b9cVar.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        b9cVar.setClipToPadding(false);
        addView(b9cVar, mgf.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        b9cVar.setOnItemClickListener(new gm6(yl8Var));
        lm6 lm6Var = new lm6();
        lm6Var.m = false;
        lm6Var.C = false;
        lm6Var.o(m93Var);
        lm6Var.n(350L);
        b9cVar.setItemAnimator(lm6Var);
        t(false);
    }

    private long getDefaultPeerId() {
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        fn6 fn6Var = this.T;
        if (fn6Var != null && fn6Var.o()) {
            if (this.T.s == null ? false : !r1.messages_enabled) {
                return this.Q;
            }
        }
        return defaultSendAs == null ? hwc.h(this.R).e() : km3.n(defaultSendAs);
    }

    private int getListViewTop() {
        ew ewVar = this.c;
        int height = ewVar.getHeight();
        for (int i = 0; i < ewVar.getChildCount(); i++) {
            height = Math.min(ewVar.getChildAt(i).getTop(), height);
        }
        return ewVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return cn.W2(xo6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.V)));
    }

    private String getStarsToastTitle() {
        return xo6.M0(2131744475, null);
    }

    private int getTotalMyStars() {
        int i = (int) this.V;
        for (int i2 = 0; i2 < this.a0.size(); i2++) {
            if (((TL_phone.groupCallDonor) this.a0.get(i2)).my) {
                i = (int) (i + ((TL_phone.groupCallDonor) this.a0.get(i2)).stars);
            }
        }
        return i;
    }

    public final void a() {
        this.V = 0L;
        g(getDefaultPeerId());
        tb8 tb8Var = ((yl8) this).m0.D1;
        sb8 sb8Var = tb8Var.a;
        sb8Var.c(tb8Var);
        sb8Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        vm6 vm6Var;
        ArrayList arrayList2;
        boolean z;
        byte b = 0;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 >= arrayList.size()) {
                i2 = -1;
                vm6Var = null;
                break;
            } else {
                if (((vm6) arrayList.get(i2)).a == i) {
                    vm6Var = (vm6) arrayList.get(i2);
                    break;
                }
                i2++;
            }
        }
        if (vm6Var != null) {
            if (vm6Var.a < 0 && vm6Var.e) {
                long j = vm6Var.g;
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
                if (((wm6) arrayList2.get(i3)).f.contains(vm6Var)) {
                    ((wm6) arrayList2.get(i3)).f.remove(vm6Var);
                    if (((wm6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((wm6) arrayList2.get(i3)).c();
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
                Collections.sort(arrayList2, new jm6(this, b));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final qm6 c(int i) {
        qm6 qm6Var;
        vm6 vm6Var;
        int i2 = 0;
        while (true) {
            ew ewVar = this.c;
            if (i2 >= ewVar.getChildCount()) {
                return null;
            }
            View childAt = ewVar.getChildAt(i2);
            if ((childAt instanceof qm6) && (vm6Var = (qm6Var = (qm6) childAt).O) != null && vm6Var.a == i) {
                return qm6Var;
            }
            i2++;
        }
    }

    public final int d(long j) {
        return ((Integer) Map.-EL.getOrDefault(this.w, Long.valueOf(j), 0)).intValue();
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.I2) {
            int i3 = 0;
            long longValue = ((Long) objArr[0]).longValue();
            TLObject tLObject = (TLObject) objArr[1];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (tLObject instanceof TL_update.TL_updateGroupCallMessage) {
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) tLObject;
                TLRPC.InputGroupCall inputGroupCall = this.S;
                if (inputGroupCall == null || inputGroupCall.id != longValue) {
                    return;
                }
                TLRPC.GroupCallMessage groupCallMessage = tL_updateGroupCallMessage.message;
                int i4 = groupCallMessage.date;
                int i5 = groupCallMessage.id;
                boolean z = groupCallMessage.from_admin;
                long n = km3.n(groupCallMessage.from_id);
                TLRPC.GroupCallMessage groupCallMessage2 = tL_updateGroupCallMessage.message;
                k(i4, i5, z, n, groupCallMessage2.message, groupCallMessage2.paid_message_stars, booleanValue);
                return;
            }
            if (tLObject instanceof TL_update.TL_updateDeleteGroupCallMessages) {
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) tLObject;
                TLRPC.InputGroupCall inputGroupCall2 = this.S;
                if (inputGroupCall2 == null || inputGroupCall2.id != longValue) {
                    return;
                }
                ArrayList<Integer> arrayList = tL_updateDeleteGroupCallMessages.messages;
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
        ew ewVar = this.c;
        if (view != ewVar) {
            return super.drawChild(canvas, view, j);
        }
        if (ewVar.getAlpha() <= 0.0f) {
            return true;
        }
        float max = Math.max(0.0f, this.O - ewVar.getTop()) + ewVar.getY();
        canvas.saveLayerAlpha(ewVar.getX(), ewVar.getY(), ewVar.getX() + ewVar.getWidth(), ewVar.getY() + ewVar.getHeight(), j38.d4, 31);
        canvas.save();
        canvas.translate(0.0f, Math.min((ewVar.getY() + ewVar.getHeight()) - max, getListViewTop()) * (1.0f - ewVar.getAlpha()));
        canvas.clipRect(0.0f, max, getWidth(), getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        RectF rectF = cn.P;
        rectF.set(0.0f, max, getWidth(), cn.M(12.0f) + max);
        b73 b73Var = this.M;
        b73Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, (ewVar.getY() + ewVar.getHeight()) - cn.M(12.0f), getWidth(), ewVar.getHeight() + ewVar.getBottom());
        b73Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        return drawChild;
    }

    public final boolean e() {
        TLRPC.InputGroupCall inputGroupCall;
        TLRPC.GroupCall groupCall;
        if (getDefaultPeerId() < 0 && getDefaultPeerId() != this.Q) {
            return false;
        }
        long j = this.Q;
        int i = this.R;
        if (j >= 0) {
            return j == hwc.h(i).e();
        }
        fn6 fn6Var = this.T;
        if (fn6Var == null || (inputGroupCall = this.S) == null || inputGroupCall.id != fn6Var.j() || (groupCall = this.T.s) == null || !groupCall.creator) {
            return hh2.w(14, pq7.v1(i).N0(Long.valueOf(-this.Q)));
        }
        return true;
    }

    public final Integer f(Long l) {
        this.h0.run();
        this.V = l.longValue();
        w51 I = new d61(this.b, new cb3()).I(R.raw.stars_topup, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        this.V = 0L;
        this.W = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        fn6 fn6Var = this.T;
        long m = fn6Var != null ? fn6Var.m() : 0L;
        if (getDefaultPeerId() == this.Q && e()) {
            z = true;
        }
        return (l.longValue() >= m || z) ? Integer.valueOf(n) : Integer.valueOf(TLObject.FLAG_31);
    }

    public abstract void g(long j);

    public TLRPC.Peer getDefaultSendAs() {
        return null;
    }

    public int getListViewContentTop() {
        ew ewVar = this.c;
        int height = ewVar.getHeight();
        for (int i = 0; i < ewVar.getChildCount(); i++) {
            height = Math.min(ewVar.getChildAt(i).getTop(), height);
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
        fn6 fn6Var = this.T;
        long m = fn6Var == null ? 0L : fn6Var.m();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return i2;
            }
            vm6 vm6Var = (vm6) arrayList.get(i);
            int i3 = vm6Var.a;
            if (i3 >= 0 && i3 > this.J && (vm6Var.b || !vm6Var.e || vm6Var.g >= m)) {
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
                TL_phone.groupCallDonor groupcalldonor = (TL_phone.groupCallDonor) this.a0.get(i);
                TLRPC.TL_messageReactor tL_messageReactor = new TLRPC.TL_messageReactor();
                tL_messageReactor.anonymous = groupcalldonor.anonymous;
                tL_messageReactor.my = groupcalldonor.my;
                tL_messageReactor.count = (int) groupcalldonor.stars;
                tL_messageReactor.peer_id = groupcalldonor.peer_id;
                arrayList.add(tL_messageReactor);
            }
        }
        long e = hwc.h(this.R).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = km3.n(defaultSendAs);
        }
        bb3 bb3Var = new bb3((byte) 1);
        ujb ujbVar = new ujb(getContext(), this.R, this.Q, null, null, arrayList, !z, true, e, bb3Var);
        yl8 yl8Var = (yl8) this;
        ujbVar.I1 = yl8Var;
        ujbVar.K1 = new gm6(yl8Var);
        ujbVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        wm6 wm6Var;
        Object[] objArr;
        Object[] objArr2 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 >= arrayList.size()) {
                int i5 = this.R;
                int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
                vm6 vm6Var = new vm6();
                vm6Var.d = i;
                vm6Var.b = z;
                vm6Var.c = j;
                vm6Var.f = tL_textWithEntities;
                vm6Var.g = j2;
                vm6Var.a = i2;
                vm6Var.e = TextUtils.isEmpty(tL_textWithEntities.text);
                int b = ps5.b(i5, (int) vm6Var.g, 0);
                long j4 = vm6Var.g;
                long j5 = 0;
                ArrayList arrayList2 = this.s;
                if (j4 <= 0 || b <= 0 || currentTime - vm6Var.d > b) {
                    j3 = 0;
                } else {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList2.size()) {
                            j3 = j5;
                            wm6Var = null;
                            break;
                        }
                        j3 = j5;
                        if (((wm6) arrayList2.get(i6)).b == j) {
                            wm6Var = (wm6) arrayList2.get(i6);
                            break;
                        } else {
                            i6++;
                            j5 = j3;
                        }
                    }
                    if (wm6Var == null) {
                        wm6Var = new wm6();
                        ArrayList arrayList3 = new ArrayList();
                        wm6Var.f = arrayList3;
                        wm6Var.a = i5;
                        wm6Var.b = j;
                        arrayList3.add(vm6Var);
                        arrayList2.add(0, wm6Var);
                        objArr = true;
                    } else {
                        wm6Var.f.add(vm6Var);
                        this.f.n1();
                        objArr = false;
                    }
                    wm6Var.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new jm6(this, objArr2 == true ? 1 : 0));
                    if (!z2) {
                        this.n.O(true);
                    }
                    if (objArr != false) {
                        this.h.m0(0);
                    }
                }
                if (!z2 && vm6Var.e) {
                    long j6 = vm6Var.g;
                    if (j6 > j3) {
                        this.U += j6;
                        i();
                    }
                }
                if (vm6Var.a >= 0) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (vm6Var.a < ((vm6) arrayList.get(size)).a) {
                            i3 = size + 1;
                            break;
                        }
                    }
                }
                i3 = 0;
                arrayList.add(i3, vm6Var);
                if (!z2) {
                    if (arrayList.size() > 2000) {
                        arrayList.subList(2000, arrayList.size()).clear();
                    }
                    this.e.O(true);
                }
                if (i3 <= 0 && !z2 && (!this.c.canScrollVertically(1) || vm6Var.a < 0)) {
                    this.d.g1(0, cn.M(100.0f));
                    int i7 = vm6Var.a;
                    if (i7 > 0) {
                        this.J = i7;
                    }
                }
                invalidate();
                yl8 yl8Var = (yl8) this;
                vr2 vr2Var = yl8Var.m0.B1;
                if (vr2Var != null) {
                    vr2Var.setCount(yl8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && vm6Var.g > j3) {
                    int i8 = 0;
                    while (true) {
                        if (i8 >= this.a0.size()) {
                            groupcalldonor = null;
                            break;
                        } else {
                            if (km3.n(((TL_phone.groupCallDonor) this.a0.get(i8)).peer_id) == vm6Var.c) {
                                groupcalldonor = (TL_phone.groupCallDonor) this.a0.get(i8);
                                break;
                            }
                            i8++;
                        }
                    }
                    if (groupcalldonor == null) {
                        groupcalldonor = new TL_phone.groupCallDonor();
                        groupcalldonor.my = hwc.h(i5).e() == vm6Var.c;
                        groupcalldonor.peer_id = pq7.v1(i5).B1(vm6Var.c);
                        groupcalldonor.stars = j3;
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            if (((wm6) arrayList2.get(i9)).b == vm6Var.c) {
                                ((wm6) arrayList2.get(i9)).b();
                                groupcalldonor.stars += ((wm6) arrayList2.get(i9)).d;
                            }
                        }
                        this.a0.add(groupcalldonor);
                    }
                    long j7 = groupcalldonor.stars;
                    long j8 = vm6Var.g;
                    long j9 = j7 + j8;
                    groupcalldonor.stars = j9;
                    h((int) j9, (int) j8, vm6Var.c);
                }
                s();
                if (z2) {
                    hm6 hm6Var = this.k0;
                    cn.r(hm6Var);
                    cn.h3(hm6Var, 100L);
                }
                fn6 fn6Var = this.T;
                if (fn6Var != null) {
                    fn6Var.O = arrayList;
                    fn6Var.P = arrayList2;
                    return;
                }
                return;
            }
            if (((vm6) arrayList.get(i4)).a == i2) {
                return;
            } else {
                i4++;
            }
        }
    }

    public final void l() {
        int i;
        u46 u46Var = this.I;
        if (u46Var != null) {
            cn.r(u46Var);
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
            wm6 wm6Var = (wm6) obj;
            ArrayList arrayList2 = wm6Var.f;
            int size2 = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                vm6 vm6Var = (vm6) obj2;
                long j2 = vm6Var.g;
                if (j2 > 0) {
                    i = currentTime;
                    i3 = Math.max(i3, ps5.b(wm6Var.a, (int) j2, 0) + vm6Var.d);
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
        u46 u46Var2 = new u46(this, (byte) 11);
        this.I = u46Var2;
        cn.h3(u46Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.R;
        final int i3 = hwc.h(i2).i();
        final TLMethod_phone_sendGroupCallMessage tLMethod_phone_sendGroupCallMessage = new TLMethod_phone_sendGroupCallMessage();
        tLMethod_phone_sendGroupCallMessage.call = this.S;
        tLMethod_phone_sendGroupCallMessage.message = tL_textWithEntities;
        if (j2 > 0) {
            tLMethod_phone_sendGroupCallMessage.flags |= 1;
            tLMethod_phone_sendGroupCallMessage.allow_paid_stars = j2;
        }
        tLMethod_phone_sendGroupCallMessage.random_id = Utilities.b.nextLong();
        tLMethod_phone_sendGroupCallMessage.flags |= 2;
        tLMethod_phone_sendGroupCallMessage.send_as = pq7.v1(i2).m1(j);
        ConnectionsManager.getInstance(hwc.w0).sendRequest(tLMethod_phone_sendGroupCallMessage, new RequestDelegate() { // from class: im6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                xm6 xm6Var = xm6.this;
                int i4 = i3;
                if (!z2) {
                    if (tL_error != null) {
                        cn.g3(new sg2(xm6Var, i4, tL_error, j2, j, tL_textWithEntities));
                        return;
                    }
                    return;
                }
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                ArrayList z0 = pq7.z0(updates, TL_update.TL_updateMessageID.class);
                int size = z0.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = z0.get(i5);
                    i5++;
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                    if (tLMethod_phone_sendGroupCallMessage.random_id == tL_updateMessageID.random_id) {
                        int i6 = tL_updateMessageID.id;
                        ArrayList arrayList = xm6Var.r;
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size2) {
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                vm6 vm6Var = (vm6) obj2;
                                if (vm6Var.a == i4) {
                                    vm6Var.a = i6;
                                    break;
                                }
                            }
                        }
                    }
                }
                pq7.v1(xm6Var.R).d4(updates, false);
            }
        });
        if (this.a0 != null && j2 > 0) {
            int i4 = 0;
            while (true) {
                if (i4 >= this.a0.size()) {
                    groupcalldonor = null;
                    break;
                }
                if (((TL_phone.groupCallDonor) this.a0.get(i4)).my) {
                    groupcalldonor = (TL_phone.groupCallDonor) this.a0.get(i4);
                    break;
                }
                i4++;
            }
            if (groupcalldonor != null) {
                groupcalldonor.stars += j2;
            } else {
                TL_phone.groupCallDonor groupcalldonor2 = new TL_phone.groupCallDonor();
                groupcalldonor2.my = true;
                groupcalldonor2.anonymous = false;
                groupcalldonor2.peer_id = pq7.v1(i2).B1(j);
                groupcalldonor2.stars = j2;
                this.a0.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(hwc.w0).getCurrentTime();
        if (j == this.Q || e()) {
            i = i3;
            z = true;
        } else {
            i = i3;
            z = false;
        }
        k(currentTime, i, z, j, tL_textWithEntities, j2, false);
        int i5 = i;
        p(false, true);
        return i5;
    }

    public final int n(TLRPC.TL_textWithEntities tL_textWithEntities, long j) {
        return m(getDefaultPeerId(), tL_textWithEntities, j);
    }

    public final void o() {
        w51 w51Var = this.d0;
        hm6 hm6Var = this.h0;
        byte b = 0;
        if (w51Var == null || !w51Var.m) {
            cb3 cb3Var = new cb3();
            q51 q51Var = new q51(getContext(), cb3Var);
            this.e0 = q51Var;
            q51Var.a.f(R.raw.stars_topup, 32, 32, null);
            this.e0.b.setText(getStarsToastTitle());
            u51 u51Var = new u51(cb3Var, getContext(), true, false);
            this.f0 = u51Var;
            u51Var.e(xo6.M0(2131744473, null));
            this.f0.b = new hm6((yl8) this, b);
            p51 p51Var = new p51(getContext(), cb3Var);
            this.g0 = p51Var;
            p51Var.b = 5000L;
            p51Var.setColor(l8c.u0(l8c.pj, cb3Var));
            this.f0.addView(this.g0, mgf.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.f0.e.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(30.0f), cn.M(8.0f));
            this.e0.setButton(this.f0);
            w51 f = w51.f(this.b, this.e0, -1);
            this.d0 = f;
            f.s = false;
            f.k(true);
            this.d0.w = hm6Var;
        }
        this.V++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.V, getDefaultPeerId());
        this.e0.b.setText(getStarsToastTitle());
        this.e0.c.setText(getStarsToastSubtitle());
        this.g0.b = 5000L;
        cn.r(hm6Var);
        cn.h3(hm6Var, 5000L);
        long j = this.V;
        tb8 tb8Var = ((yl8) this).m0.D1;
        sb8 sb8Var = tb8Var.a;
        sb8Var.c(tb8Var);
        if (sb8Var.s) {
            sb8Var.s = false;
            sb8Var.a(1.0f, null);
        }
        ArrayList arrayList = sb8Var.e;
        while (arrayList.size() > 4) {
            ((vj9) arrayList.remove(0)).y(true);
        }
        int[] iArr = sb8Var.f;
        vj9 vj9Var = new vj9(iArr[Utilities.c.nextInt(iArr.length)], cn.M(70.0f), cn.M(70.0f));
        vj9Var.N(sb8Var);
        vj9Var.F(true);
        vj9Var.G(0);
        vj9Var.start();
        arrayList.add(vj9Var);
        sb8Var.invalidate();
        jp jpVar = sb8Var.c;
        jpVar.a();
        jpVar.t("+".concat(xo6.E(j, ',')), true, true);
        qb8 qb8Var = sb8Var.d;
        cn.r(qb8Var);
        cn.h3(qb8Var, 1500L);
        tb8Var.getLocationInWindow(tb8Var.J);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - tb8Var.H;
        float f2 = tb8Var.I;
        if (j2 < 100) {
            tb8Var.I = f2 + 0.5f;
        } else {
            tb8Var.I = Utilities.i(1.0f - ((j2 - 100) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.b0((tb8Var.getWidth() / 2.0f) + r0[0], (tb8Var.getHeight() / 2.0f) + r0[1], Utilities.i(tb8Var.I, 0.9f, 0.3f));
            tb8Var.I = 0.0f;
            tb8Var.H = currentTimeMillis;
        }
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.S != null) {
            hm6 hm6Var = this.c0;
            cn.r(hm6Var);
            cn.g3(hm6Var);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.S != null) {
            cn.r(this.c0);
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

    public final boolean q(long j, TLRPC.InputGroupCall inputGroupCall) {
        boolean z;
        TLRPC.InputGroupCall inputGroupCall2 = this.S;
        if ((inputGroupCall2 == null ? 0L : inputGroupCall2.id) != (inputGroupCall != null ? inputGroupCall.id : 0L)) {
            this.r.clear();
            z = true;
            this.e.O(true);
        } else {
            z = false;
        }
        TLRPC.InputGroupCall inputGroupCall3 = this.S;
        int i = j38.I2;
        int i2 = this.R;
        if (inputGroupCall3 != null) {
            j38.f(i2).n(this, i);
        }
        this.Q = j;
        this.S = inputGroupCall;
        if (inputGroupCall != null) {
            j38.f(i2).b(this, i);
        }
        if (z) {
            this.h0.run();
            hm6 hm6Var = this.c0;
            if (inputGroupCall == null) {
                cn.r(hm6Var);
                return z;
            }
            hm6Var.run();
        }
        return z;
    }

    public final float r() {
        return Math.max(Math.max(0.0f, this.O - r0.getTop()), getListViewContentTop()) + this.c.getY();
    }

    public final void s() {
        um6 um6Var;
        wm6 wm6Var;
        qm6 qm6Var;
        vm6 vm6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a0;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new d53((byte) 29));
        int size = arrayList.size();
        int i = 0;
        int i2 = TLObject.FLAG_31;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            TL_phone.groupCallDonor groupcalldonor = (TL_phone.groupCallDonor) obj;
            int i5 = (int) groupcalldonor.stars;
            if (i5 != i2) {
                i3++;
                i2 = i5;
            }
            if (i3 > 3) {
                break;
            } else {
                hashMap.put(Long.valueOf(km3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
            }
        }
        int i6 = 0;
        while (true) {
            ew ewVar = this.c;
            if (i6 >= ewVar.getChildCount()) {
                break;
            }
            View childAt = ewVar.getChildAt(i6);
            if ((childAt instanceof qm6) && (vm6Var = (qm6Var = (qm6) childAt).O) != null) {
                int d = d(vm6Var.c);
                vm6 vm6Var2 = qm6Var.O;
                if (d != vm6Var2.h) {
                    vm6Var2.h = d;
                    qm6Var.set(vm6Var2);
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
            vm6 vm6Var3 = (vm6) arrayList3.get(i7);
            int d2 = d(vm6Var3.c);
            if (d2 != vm6Var3.h) {
                vm6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            b9c b9cVar = this.f;
            if (i8 >= b9cVar.getChildCount()) {
                break;
            }
            View childAt2 = b9cVar.getChildAt(i8);
            if ((childAt2 instanceof um6) && (wm6Var = (um6Var = (um6) childAt2).f) != null) {
                int d3 = d(wm6Var.b);
                wm6 wm6Var2 = um6Var.f;
                if (d3 != wm6Var2.e) {
                    wm6Var2.e = d3;
                    um6Var.set(wm6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i >= arrayList4.size()) {
                return;
            }
            wm6 wm6Var3 = (wm6) arrayList4.get(i);
            int d4 = d(wm6Var3.b);
            if (d4 != wm6Var3.e) {
                wm6Var3.e = d4;
            }
            i++;
        }
    }

    public void setAllowTouches(boolean z) {
        this.K = z;
    }

    public void setLivePlayer(fn6 fn6Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        byte b = 0;
        boolean z = this.T == null;
        this.T = fn6Var;
        if (!z || fn6Var == null || (arrayList = fn6Var.O) == null || (arrayList2 = fn6Var.P) == null || arrayList == (arrayList3 = this.r) || arrayList2 == (arrayList4 = this.s) || !arrayList3.isEmpty() || !arrayList4.isEmpty()) {
            return;
        }
        arrayList3.addAll(fn6Var.O);
        arrayList4.addAll(fn6Var.P);
        this.e.O(true);
        ConnectionsManager.getInstance(this.R).getCurrentTime();
        Collections.sort(arrayList4, new jm6(this, b));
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
        b9c b9cVar = this.f;
        ew ewVar = this.c;
        if (z) {
            ViewPropertyAnimator translationY = ewVar.animate().translationY(this.N ? 0.0f : cn.M(35.0f));
            m93 m93Var = m93.h;
            translationY.setInterpolator(m93Var).setUpdateListener(new bm6(this, (byte) 2)).setDuration(420L).start();
            b9cVar.animate().translationY(this.N ? 0.0f : cn.M(35.0f)).alpha(this.N ? 1.0f : 0.0f).setInterpolator(m93Var).setDuration(420L).start();
            return;
        }
        ewVar.setTranslationY(!isEmpty ? 0.0f : cn.M(35.0f));
        b9cVar.setTranslationY(this.N ? 0.0f : cn.M(35.0f));
        b9cVar.setAlpha(this.N ? 1.0f : 0.0f);
        invalidate();
    }
}
