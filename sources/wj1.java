// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wj1 extends LinearLayout {
    public static final /* synthetic */ int H = 0;
    public final int a;
    public final sj1 b;
    public final vj1 c;
    public final ke d;
    public final FrameLayout e;
    public final long f;
    public final fj1 h;
    public String n;
    public final ArrayList r;
    public final ArrayList s;
    public String w;
    public final boolean[] x;
    public final /* synthetic */ zj1 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj1(zj1 zj1Var, Activity activity, int i, long j, int i2, fj1 fj1Var, ave aveVar) {
        super(activity);
        this.y = zj1Var;
        this.n = "";
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = "";
        this.x = new boolean[]{false, false};
        this.a = i;
        this.f = j;
        this.h = fj1Var;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        sj1 sj1Var = new sj1(this, activity, aveVar, zj1Var);
        this.b = sj1Var;
        vj1 vj1Var = new vj1(this, activity, i, j, i2, aveVar);
        this.c = vj1Var;
        sj1Var.setAdapter(vj1Var);
        rrf m = sj1Var.m(-2, true);
        n15 n15Var = zj1Var.g1;
        if (n15Var != null) {
            n15Var.c(sj1Var);
        }
        ke keVar = new ke((byte) 9, activity, this);
        this.d = keVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.e = frameLayout;
        frameLayout.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        m.setWrapContent(true);
        frameLayout.addView(m, f2i.e(-2, 48, 48));
        keVar.addView(frameLayout, f2i.e(-2, -2, 49));
        addView(sj1Var, f2i.o(-1, -1));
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
                tie tieVar = new tie();
                tieVar.ton = true;
                tieVar.peer = rd7.w1(i2).n1(j);
                tieVar.offset = this.n;
                tieVar.limit = this.r.isEmpty() ? 5 : 20;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                final byte b2 = 0;
                connectionsManager.sendRequest(tieVar, new RequestDelegate(this) { // from class: qj1
                    public final /* synthetic */ wj1 b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final bvb bvbVar) {
                        switch (b2) {
                            case 0:
                                final byte b3 = 1;
                                final wj1 wj1Var = this.b;
                                final int i3 = i;
                                final boolean z = a;
                                final boolean z2 = b;
                                pm.h3(new Runnable() { // from class: rj1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        fj1 fj1Var;
                                        fj1 fj1Var2;
                                        byte b4 = b3;
                                        boolean z3 = z2;
                                        boolean z4 = z;
                                        bvb bvbVar2 = bvbVar;
                                        int i4 = i3;
                                        TLObject tLObject2 = tLObject;
                                        wj1 wj1Var2 = wj1Var;
                                        switch (b4) {
                                            case 0:
                                                int i5 = wj1Var2.a;
                                                if (tLObject2 instanceof yrd) {
                                                    yrd yrdVar = (yrd) tLObject2;
                                                    rd7.w1(i5).o4(yrdVar.users, false);
                                                    rd7.w1(i5).h4(yrdVar.chats, false);
                                                    wj1Var2.s.addAll(yrdVar.history);
                                                    wj1Var2.w = yrdVar.next_offset;
                                                    wj1Var2.x[i4] = false;
                                                    wj1Var2.d();
                                                } else if (bvbVar2 != null) {
                                                    d41.c0(bvbVar2);
                                                }
                                                if (wj1Var2.a() != z4 && (fj1Var = wj1Var2.h) != null) {
                                                    fj1Var.run();
                                                }
                                                if (wj1Var2.b(i4) != z3) {
                                                    wj1Var2.e();
                                                    break;
                                                }
                                                break;
                                            default:
                                                boolean[] zArr2 = wj1Var2.x;
                                                int i6 = wj1Var2.a;
                                                if (tLObject2 instanceof yrd) {
                                                    yrd yrdVar2 = (yrd) tLObject2;
                                                    rd7.w1(i6).o4(yrdVar2.users, false);
                                                    rd7.w1(i6).h4(yrdVar2.chats, false);
                                                    wj1Var2.r.addAll(yrdVar2.history);
                                                    wj1Var2.n = yrdVar2.next_offset;
                                                    zArr2[i4] = false;
                                                    wj1Var2.d();
                                                } else if (bvbVar2 != null) {
                                                    wj1Var2.n = null;
                                                    zArr2[i4] = false;
                                                    if (wj1Var2.y.e1) {
                                                        d41.c0(bvbVar2);
                                                    }
                                                }
                                                if (wj1Var2.a() != z4 && (fj1Var2 = wj1Var2.h) != null) {
                                                    fj1Var2.run();
                                                }
                                                if (wj1Var2.b(i4) != z3) {
                                                    wj1Var2.e();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b4 = 0;
                                final wj1 wj1Var2 = this.b;
                                final int i4 = i;
                                final boolean z3 = a;
                                final boolean z4 = b;
                                pm.h3(new Runnable() { // from class: rj1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        fj1 fj1Var;
                                        fj1 fj1Var2;
                                        byte b42 = b4;
                                        boolean z32 = z4;
                                        boolean z42 = z3;
                                        bvb bvbVar2 = bvbVar;
                                        int i42 = i4;
                                        TLObject tLObject2 = tLObject;
                                        wj1 wj1Var22 = wj1Var2;
                                        switch (b42) {
                                            case 0:
                                                int i5 = wj1Var22.a;
                                                if (tLObject2 instanceof yrd) {
                                                    yrd yrdVar = (yrd) tLObject2;
                                                    rd7.w1(i5).o4(yrdVar.users, false);
                                                    rd7.w1(i5).h4(yrdVar.chats, false);
                                                    wj1Var22.s.addAll(yrdVar.history);
                                                    wj1Var22.w = yrdVar.next_offset;
                                                    wj1Var22.x[i42] = false;
                                                    wj1Var22.d();
                                                } else if (bvbVar2 != null) {
                                                    d41.c0(bvbVar2);
                                                }
                                                if (wj1Var22.a() != z42 && (fj1Var = wj1Var22.h) != null) {
                                                    fj1Var.run();
                                                }
                                                if (wj1Var22.b(i42) != z32) {
                                                    wj1Var22.e();
                                                    break;
                                                }
                                                break;
                                            default:
                                                boolean[] zArr2 = wj1Var22.x;
                                                int i6 = wj1Var22.a;
                                                if (tLObject2 instanceof yrd) {
                                                    yrd yrdVar2 = (yrd) tLObject2;
                                                    rd7.w1(i6).o4(yrdVar2.users, false);
                                                    rd7.w1(i6).h4(yrdVar2.chats, false);
                                                    wj1Var22.r.addAll(yrdVar2.history);
                                                    wj1Var22.n = yrdVar2.next_offset;
                                                    zArr2[i42] = false;
                                                    wj1Var22.d();
                                                } else if (bvbVar2 != null) {
                                                    wj1Var22.n = null;
                                                    zArr2[i42] = false;
                                                    if (wj1Var22.y.e1) {
                                                        d41.c0(bvbVar2);
                                                    }
                                                }
                                                if (wj1Var22.a() != z42 && (fj1Var2 = wj1Var22.h) != null) {
                                                    fj1Var2.run();
                                                }
                                                if (wj1Var22.b(i42) != z32) {
                                                    wj1Var22.e();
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
            tie tieVar2 = new tie();
            tieVar2.ton = false;
            tieVar2.peer = rd7.w1(i2).n1(j);
            tieVar2.offset = this.w;
            tieVar2.limit = this.s.isEmpty() ? 5 : 20;
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
            final byte b3 = 1;
            connectionsManager2.sendRequest(tieVar2, new RequestDelegate(this) { // from class: qj1
                public final /* synthetic */ wj1 b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final bvb bvbVar) {
                    switch (b3) {
                        case 0:
                            final byte b32 = 1;
                            final wj1 wj1Var = this.b;
                            final int i3 = i;
                            final boolean z = a;
                            final boolean z2 = b;
                            pm.h3(new Runnable() { // from class: rj1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    fj1 fj1Var;
                                    fj1 fj1Var2;
                                    byte b42 = b32;
                                    boolean z32 = z2;
                                    boolean z42 = z;
                                    bvb bvbVar2 = bvbVar;
                                    int i42 = i3;
                                    TLObject tLObject2 = tLObject;
                                    wj1 wj1Var22 = wj1Var;
                                    switch (b42) {
                                        case 0:
                                            int i5 = wj1Var22.a;
                                            if (tLObject2 instanceof yrd) {
                                                yrd yrdVar = (yrd) tLObject2;
                                                rd7.w1(i5).o4(yrdVar.users, false);
                                                rd7.w1(i5).h4(yrdVar.chats, false);
                                                wj1Var22.s.addAll(yrdVar.history);
                                                wj1Var22.w = yrdVar.next_offset;
                                                wj1Var22.x[i42] = false;
                                                wj1Var22.d();
                                            } else if (bvbVar2 != null) {
                                                d41.c0(bvbVar2);
                                            }
                                            if (wj1Var22.a() != z42 && (fj1Var = wj1Var22.h) != null) {
                                                fj1Var.run();
                                            }
                                            if (wj1Var22.b(i42) != z32) {
                                                wj1Var22.e();
                                                break;
                                            }
                                            break;
                                        default:
                                            boolean[] zArr2 = wj1Var22.x;
                                            int i6 = wj1Var22.a;
                                            if (tLObject2 instanceof yrd) {
                                                yrd yrdVar2 = (yrd) tLObject2;
                                                rd7.w1(i6).o4(yrdVar2.users, false);
                                                rd7.w1(i6).h4(yrdVar2.chats, false);
                                                wj1Var22.r.addAll(yrdVar2.history);
                                                wj1Var22.n = yrdVar2.next_offset;
                                                zArr2[i42] = false;
                                                wj1Var22.d();
                                            } else if (bvbVar2 != null) {
                                                wj1Var22.n = null;
                                                zArr2[i42] = false;
                                                if (wj1Var22.y.e1) {
                                                    d41.c0(bvbVar2);
                                                }
                                            }
                                            if (wj1Var22.a() != z42 && (fj1Var2 = wj1Var22.h) != null) {
                                                fj1Var2.run();
                                            }
                                            if (wj1Var22.b(i42) != z32) {
                                                wj1Var22.e();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b4 = 0;
                            final wj1 wj1Var2 = this.b;
                            final int i4 = i;
                            final boolean z3 = a;
                            final boolean z4 = b;
                            pm.h3(new Runnable() { // from class: rj1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    fj1 fj1Var;
                                    fj1 fj1Var2;
                                    byte b42 = b4;
                                    boolean z32 = z4;
                                    boolean z42 = z3;
                                    bvb bvbVar2 = bvbVar;
                                    int i42 = i4;
                                    TLObject tLObject2 = tLObject;
                                    wj1 wj1Var22 = wj1Var2;
                                    switch (b42) {
                                        case 0:
                                            int i5 = wj1Var22.a;
                                            if (tLObject2 instanceof yrd) {
                                                yrd yrdVar = (yrd) tLObject2;
                                                rd7.w1(i5).o4(yrdVar.users, false);
                                                rd7.w1(i5).h4(yrdVar.chats, false);
                                                wj1Var22.s.addAll(yrdVar.history);
                                                wj1Var22.w = yrdVar.next_offset;
                                                wj1Var22.x[i42] = false;
                                                wj1Var22.d();
                                            } else if (bvbVar2 != null) {
                                                d41.c0(bvbVar2);
                                            }
                                            if (wj1Var22.a() != z42 && (fj1Var = wj1Var22.h) != null) {
                                                fj1Var.run();
                                            }
                                            if (wj1Var22.b(i42) != z32) {
                                                wj1Var22.e();
                                                break;
                                            }
                                            break;
                                        default:
                                            boolean[] zArr2 = wj1Var22.x;
                                            int i6 = wj1Var22.a;
                                            if (tLObject2 instanceof yrd) {
                                                yrd yrdVar2 = (yrd) tLObject2;
                                                rd7.w1(i6).o4(yrdVar2.users, false);
                                                rd7.w1(i6).h4(yrdVar2.chats, false);
                                                wj1Var22.r.addAll(yrdVar2.history);
                                                wj1Var22.n = yrdVar2.next_offset;
                                                zArr2[i42] = false;
                                                wj1Var22.d();
                                            } else if (bvbVar2 != null) {
                                                wj1Var22.n = null;
                                                zArr2[i42] = false;
                                                if (wj1Var22.y.e1) {
                                                    d41.c0(bvbVar2);
                                                }
                                            }
                                            if (wj1Var22.a() != z42 && (fj1Var2 = wj1Var22.h) != null) {
                                                fj1Var2.run();
                                            }
                                            if (wj1Var22.b(i42) != z32) {
                                                wj1Var22.e();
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
            sj1 sj1Var = this.b;
            if (i >= sj1Var.getViewPages().length) {
                return;
            }
            View view = sj1Var.getViewPages()[i];
            if (view instanceof uj1) {
                uj1 uj1Var = (uj1) view;
                ogf ogfVar = uj1Var.a;
                ogfVar.j3.O(true);
                if (ogfVar.canScrollVertically(1)) {
                    for (int i2 = 0; i2 < ogfVar.getChildCount(); i2++) {
                        if (!(ogfVar.getChildAt(i2) instanceof fl4)) {
                        }
                    }
                }
                uj1Var.e.run();
                break;
            }
            i++;
        }
    }

    public final void e() {
        vj1 vj1Var = this.c;
        ArrayList arrayList = vj1Var.e;
        ArrayList arrayList2 = vj1Var.e;
        int size = arrayList.size();
        sj1 sj1Var = this.b;
        int h = size == 0 ? -1 : vj1Var.h(sj1Var.getCurrentPosition());
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            i |= 1 << vj1Var.h(i2);
        }
        vj1Var.i();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            int h2 = vj1Var.h(i5);
            i3 |= 1 << h2;
            if (h2 == h) {
                i4 = i5;
            }
        }
        if (i == i3) {
            return;
        }
        sj1Var.onTouchEvent(null);
        sj1Var.setPosition(i4);
        sj1Var.J();
        sj1Var.n(false);
        this.y.s();
    }

    public a89 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof uj1) {
            return ((uj1) currentView).a;
        }
        return null;
    }
}
