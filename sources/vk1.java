// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vk1 extends LinearLayout {
    public static final /* synthetic */ int H = 0;
    public final int a;
    public final rk1 b;
    public final uk1 c;
    public final ie d;
    public final FrameLayout e;
    public final long f;
    public final ek1 h;
    public String n;
    public final ArrayList r;
    public final ArrayList s;
    public String w;
    public final boolean[] x;
    public final /* synthetic */ zk1 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk1(zk1 zk1Var, Activity activity, int i, long j, int i2, ek1 ek1Var, ule uleVar) {
        super(activity);
        this.y = zk1Var;
        this.n = "";
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = "";
        this.x = new boolean[]{false, false};
        this.a = i;
        this.f = j;
        this.h = ek1Var;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        rk1 rk1Var = new rk1(this, activity, uleVar, zk1Var);
        this.b = rk1Var;
        uk1 uk1Var = new uk1(this, activity, i, j, i2, uleVar);
        this.c = uk1Var;
        rk1Var.setAdapter(uk1Var);
        pjf l = rk1Var.l(-2, true);
        d65 d65Var = zk1Var.g1;
        if (d65Var != null) {
            d65Var.c(rk1Var);
        }
        ie ieVar = new ie((byte) 9, activity, this);
        this.d = ieVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.e = frameLayout;
        frameLayout.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        l.setWrapContent(true);
        frameLayout.addView(l, euh.e(-2, 48, 48));
        ieVar.addView(frameLayout, euh.e(-2, -2, 49));
        addView(rk1Var, euh.o(-1, -1));
        c(1);
        c(0);
    }

    public final boolean a() {
        return (this.r.isEmpty() && this.s.isEmpty()) ? false : true;
    }

    public final boolean b(int i) {
        boolean isEmpty;
        if (i == 1) {
            isEmpty = this.r.isEmpty();
        } else {
            if (i != 0) {
                return false;
            }
            isEmpty = this.s.isEmpty();
        }
        return !isEmpty;
    }

    public final void c(final int i) {
        boolean[] zArr = this.x;
        if (zArr[i]) {
            return;
        }
        final boolean a = a();
        final boolean b = b(i);
        long j = this.f;
        int i2 = this.a;
        if (i == 1) {
            if (this.n != null) {
                zArr[i] = true;
                k9e k9eVar = new k9e();
                k9eVar.ton = true;
                k9eVar.peer = mk7.w1(i2).n1(j);
                k9eVar.offset = this.n;
                k9eVar.limit = this.r.isEmpty() ? 5 : 20;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                final byte b2 = 0;
                connectionsManager.sendRequest(k9eVar, new RequestDelegate(this) { // from class: pk1
                    public final /* synthetic */ vk1 b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b2) {
                            case 0:
                                final byte b3 = 1;
                                final vk1 vk1Var = this.b;
                                final int i3 = i;
                                final boolean z = a;
                                final boolean z2 = b;
                                nm.h3(new Runnable() { // from class: qk1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ek1 ek1Var;
                                        ek1 ek1Var2;
                                        byte b4 = b3;
                                        boolean z3 = z2;
                                        boolean z4 = z;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i4 = i3;
                                        TLObject tLObject2 = tLObject;
                                        vk1 vk1Var2 = vk1Var;
                                        switch (b4) {
                                            case 0:
                                                int i5 = vk1Var2.a;
                                                if (tLObject2 instanceof ajd) {
                                                    ajd ajdVar = (ajd) tLObject2;
                                                    mk7.w1(i5).o4(ajdVar.users, false);
                                                    mk7.w1(i5).h4(ajdVar.chats, false);
                                                    vk1Var2.s.addAll(ajdVar.history);
                                                    vk1Var2.w = ajdVar.next_offset;
                                                    vk1Var2.x[i4] = false;
                                                    vk1Var2.d();
                                                } else if (tL_error2 != null) {
                                                    v41.e0(tL_error2);
                                                }
                                                if (vk1Var2.a() != z4 && (ek1Var = vk1Var2.h) != null) {
                                                    ek1Var.run();
                                                }
                                                if (vk1Var2.b(i4) != z3) {
                                                    vk1Var2.e();
                                                    break;
                                                }
                                                break;
                                            default:
                                                boolean[] zArr2 = vk1Var2.x;
                                                int i6 = vk1Var2.a;
                                                if (tLObject2 instanceof ajd) {
                                                    ajd ajdVar2 = (ajd) tLObject2;
                                                    mk7.w1(i6).o4(ajdVar2.users, false);
                                                    mk7.w1(i6).h4(ajdVar2.chats, false);
                                                    vk1Var2.r.addAll(ajdVar2.history);
                                                    vk1Var2.n = ajdVar2.next_offset;
                                                    zArr2[i4] = false;
                                                    vk1Var2.d();
                                                } else if (tL_error2 != null) {
                                                    vk1Var2.n = null;
                                                    zArr2[i4] = false;
                                                    if (vk1Var2.y.e1) {
                                                        v41.e0(tL_error2);
                                                    }
                                                }
                                                if (vk1Var2.a() != z4 && (ek1Var2 = vk1Var2.h) != null) {
                                                    ek1Var2.run();
                                                }
                                                if (vk1Var2.b(i4) != z3) {
                                                    vk1Var2.e();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b4 = 0;
                                final vk1 vk1Var2 = this.b;
                                final int i4 = i;
                                final boolean z3 = a;
                                final boolean z4 = b;
                                nm.h3(new Runnable() { // from class: qk1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ek1 ek1Var;
                                        ek1 ek1Var2;
                                        byte b42 = b4;
                                        boolean z32 = z4;
                                        boolean z42 = z3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        int i42 = i4;
                                        TLObject tLObject2 = tLObject;
                                        vk1 vk1Var22 = vk1Var2;
                                        switch (b42) {
                                            case 0:
                                                int i5 = vk1Var22.a;
                                                if (tLObject2 instanceof ajd) {
                                                    ajd ajdVar = (ajd) tLObject2;
                                                    mk7.w1(i5).o4(ajdVar.users, false);
                                                    mk7.w1(i5).h4(ajdVar.chats, false);
                                                    vk1Var22.s.addAll(ajdVar.history);
                                                    vk1Var22.w = ajdVar.next_offset;
                                                    vk1Var22.x[i42] = false;
                                                    vk1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    v41.e0(tL_error2);
                                                }
                                                if (vk1Var22.a() != z42 && (ek1Var = vk1Var22.h) != null) {
                                                    ek1Var.run();
                                                }
                                                if (vk1Var22.b(i42) != z32) {
                                                    vk1Var22.e();
                                                    break;
                                                }
                                                break;
                                            default:
                                                boolean[] zArr2 = vk1Var22.x;
                                                int i6 = vk1Var22.a;
                                                if (tLObject2 instanceof ajd) {
                                                    ajd ajdVar2 = (ajd) tLObject2;
                                                    mk7.w1(i6).o4(ajdVar2.users, false);
                                                    mk7.w1(i6).h4(ajdVar2.chats, false);
                                                    vk1Var22.r.addAll(ajdVar2.history);
                                                    vk1Var22.n = ajdVar2.next_offset;
                                                    zArr2[i42] = false;
                                                    vk1Var22.d();
                                                } else if (tL_error2 != null) {
                                                    vk1Var22.n = null;
                                                    zArr2[i42] = false;
                                                    if (vk1Var22.y.e1) {
                                                        v41.e0(tL_error2);
                                                    }
                                                }
                                                if (vk1Var22.a() != z42 && (ek1Var2 = vk1Var22.h) != null) {
                                                    ek1Var2.run();
                                                }
                                                if (vk1Var22.b(i42) != z32) {
                                                    vk1Var22.e();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        if (i == 0 && this.w != null && this.y.f1) {
            zArr[i] = true;
            k9e k9eVar2 = new k9e();
            k9eVar2.ton = false;
            k9eVar2.peer = mk7.w1(i2).n1(j);
            k9eVar2.offset = this.w;
            k9eVar2.limit = this.s.isEmpty() ? 5 : 20;
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
            final byte b3 = 1;
            connectionsManager2.sendRequest(k9eVar2, new RequestDelegate(this) { // from class: pk1
                public final /* synthetic */ vk1 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b3) {
                        case 0:
                            final byte b32 = 1;
                            final vk1 vk1Var = this.b;
                            final int i3 = i;
                            final boolean z = a;
                            final boolean z2 = b;
                            nm.h3(new Runnable() { // from class: qk1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ek1 ek1Var;
                                    ek1 ek1Var2;
                                    byte b42 = b32;
                                    boolean z32 = z2;
                                    boolean z42 = z;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    int i42 = i3;
                                    TLObject tLObject2 = tLObject;
                                    vk1 vk1Var22 = vk1Var;
                                    switch (b42) {
                                        case 0:
                                            int i5 = vk1Var22.a;
                                            if (tLObject2 instanceof ajd) {
                                                ajd ajdVar = (ajd) tLObject2;
                                                mk7.w1(i5).o4(ajdVar.users, false);
                                                mk7.w1(i5).h4(ajdVar.chats, false);
                                                vk1Var22.s.addAll(ajdVar.history);
                                                vk1Var22.w = ajdVar.next_offset;
                                                vk1Var22.x[i42] = false;
                                                vk1Var22.d();
                                            } else if (tL_error2 != null) {
                                                v41.e0(tL_error2);
                                            }
                                            if (vk1Var22.a() != z42 && (ek1Var = vk1Var22.h) != null) {
                                                ek1Var.run();
                                            }
                                            if (vk1Var22.b(i42) != z32) {
                                                vk1Var22.e();
                                                break;
                                            }
                                            break;
                                        default:
                                            boolean[] zArr2 = vk1Var22.x;
                                            int i6 = vk1Var22.a;
                                            if (tLObject2 instanceof ajd) {
                                                ajd ajdVar2 = (ajd) tLObject2;
                                                mk7.w1(i6).o4(ajdVar2.users, false);
                                                mk7.w1(i6).h4(ajdVar2.chats, false);
                                                vk1Var22.r.addAll(ajdVar2.history);
                                                vk1Var22.n = ajdVar2.next_offset;
                                                zArr2[i42] = false;
                                                vk1Var22.d();
                                            } else if (tL_error2 != null) {
                                                vk1Var22.n = null;
                                                zArr2[i42] = false;
                                                if (vk1Var22.y.e1) {
                                                    v41.e0(tL_error2);
                                                }
                                            }
                                            if (vk1Var22.a() != z42 && (ek1Var2 = vk1Var22.h) != null) {
                                                ek1Var2.run();
                                            }
                                            if (vk1Var22.b(i42) != z32) {
                                                vk1Var22.e();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b4 = 0;
                            final vk1 vk1Var2 = this.b;
                            final int i4 = i;
                            final boolean z3 = a;
                            final boolean z4 = b;
                            nm.h3(new Runnable() { // from class: qk1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ek1 ek1Var;
                                    ek1 ek1Var2;
                                    byte b42 = b4;
                                    boolean z32 = z4;
                                    boolean z42 = z3;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    int i42 = i4;
                                    TLObject tLObject2 = tLObject;
                                    vk1 vk1Var22 = vk1Var2;
                                    switch (b42) {
                                        case 0:
                                            int i5 = vk1Var22.a;
                                            if (tLObject2 instanceof ajd) {
                                                ajd ajdVar = (ajd) tLObject2;
                                                mk7.w1(i5).o4(ajdVar.users, false);
                                                mk7.w1(i5).h4(ajdVar.chats, false);
                                                vk1Var22.s.addAll(ajdVar.history);
                                                vk1Var22.w = ajdVar.next_offset;
                                                vk1Var22.x[i42] = false;
                                                vk1Var22.d();
                                            } else if (tL_error2 != null) {
                                                v41.e0(tL_error2);
                                            }
                                            if (vk1Var22.a() != z42 && (ek1Var = vk1Var22.h) != null) {
                                                ek1Var.run();
                                            }
                                            if (vk1Var22.b(i42) != z32) {
                                                vk1Var22.e();
                                                break;
                                            }
                                            break;
                                        default:
                                            boolean[] zArr2 = vk1Var22.x;
                                            int i6 = vk1Var22.a;
                                            if (tLObject2 instanceof ajd) {
                                                ajd ajdVar2 = (ajd) tLObject2;
                                                mk7.w1(i6).o4(ajdVar2.users, false);
                                                mk7.w1(i6).h4(ajdVar2.chats, false);
                                                vk1Var22.r.addAll(ajdVar2.history);
                                                vk1Var22.n = ajdVar2.next_offset;
                                                zArr2[i42] = false;
                                                vk1Var22.d();
                                            } else if (tL_error2 != null) {
                                                vk1Var22.n = null;
                                                zArr2[i42] = false;
                                                if (vk1Var22.y.e1) {
                                                    v41.e0(tL_error2);
                                                }
                                            }
                                            if (vk1Var22.a() != z42 && (ek1Var2 = vk1Var22.h) != null) {
                                                ek1Var2.run();
                                            }
                                            if (vk1Var22.b(i42) != z32) {
                                                vk1Var22.e();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
        }
    }

    public final void d() {
        int i = 0;
        while (true) {
            rk1 rk1Var = this.b;
            if (i >= rk1Var.getViewPages().length) {
                return;
            }
            View view = rk1Var.getViewPages()[i];
            if (view instanceof tk1) {
                tk1 tk1Var = (tk1) view;
                l8f l8fVar = tk1Var.a;
                l8fVar.j3.O(true);
                if (l8fVar.canScrollVertically(1)) {
                    for (int i2 = 0; i2 < l8fVar.getChildCount(); i2++) {
                        if (!(l8fVar.getChildAt(i2) instanceof lp4)) {
                        }
                    }
                }
                tk1Var.e.run();
                break;
            }
            i++;
        }
    }

    public final void e() {
        uk1 uk1Var = this.c;
        ArrayList arrayList = uk1Var.e;
        ArrayList arrayList2 = uk1Var.e;
        int size = arrayList.size();
        rk1 rk1Var = this.b;
        int h = size == 0 ? -1 : uk1Var.h(rk1Var.getCurrentPosition());
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            i |= 1 << uk1Var.h(i2);
        }
        uk1Var.i();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            int h2 = uk1Var.h(i5);
            i3 |= 1 << h2;
            if (h2 == h) {
                i4 = i5;
            }
        }
        if (i == i3) {
            return;
        }
        rk1Var.onTouchEvent(null);
        rk1Var.setPosition(i4);
        rk1Var.J();
        rk1Var.n(false);
        this.y.s();
    }

    public ch9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof tk1) {
            return ((tk1) currentView).a;
        }
        return null;
    }
}
