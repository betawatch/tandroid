// default package

import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.TimeZone;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v86(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        int i;
        l1b l1bVar;
        byte b = this.a;
        Integer num = null;
        byte b2 = 2;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((w86) obj).a.B0.setVisibility(8);
                break;
            case 1:
                h96 h96Var = (h96) obj;
                LaunchActivity launchActivity = h96Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.F();
                if (z != launchActivity.N0) {
                    h96Var.requestLayout();
                    break;
                }
                break;
            case 2:
                qb6 qb6Var = ((ib6) obj).c;
                qb6Var.n1.presentFragment(pdb.e0(qb6Var.a1(), true));
                break;
            case 3:
                hd6 hd6Var = (hd6) obj;
                hb9 hb9Var = hd6Var.d;
                if (hb9Var != null) {
                    hd6Var.i0(hb9Var.getCurrentLink());
                    break;
                }
                break;
            case 4:
                cg6 cg6Var = (cg6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = cg6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    bg6 bg6Var = (bg6) obj2;
                    if (bg6Var.b && uptimeMillis - bg6Var.c > 5000) {
                        arrayList.remove(bg6Var);
                        cg6Var.removeView(bg6Var);
                    }
                }
                v86 v86Var = cg6Var.h;
                cg6Var.removeCallbacks(v86Var);
                if (!arrayList.isEmpty()) {
                    cg6Var.postDelayed(v86Var, 500L);
                    break;
                }
                break;
            case 5:
                wg6 wg6Var = (wg6) obj;
                ArrayList arrayList3 = wg6Var.s;
                v86 v86Var2 = wg6Var.F;
                if (v86Var2 != null) {
                    bm.r(v86Var2);
                    wg6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(wg6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    vg6 vg6Var = (vg6) arrayList3.get(size2);
                    ArrayList arrayList4 = vg6Var.f;
                    int size3 = arrayList4.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size3) {
                            Object obj3 = arrayList4.get(i3);
                            i3++;
                            ug6 ug6Var = (ug6) obj3;
                            long j = ug6Var.g;
                            if (j <= 0 || currentTime - ug6Var.d > bn5.b(vg6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new ig6(wg6Var, (byte) 0));
                wg6Var.n.O(true);
                wg6Var.t(true);
                wg6Var.l();
                break;
            case 6:
                zo8 zo8Var = ((hh6) obj).e.a;
                if (zo8Var != null) {
                    zo8Var.e();
                    break;
                }
                break;
            case 7:
                ((SurfaceTexture) obj).release();
                break;
            case 8:
                if (!((wi6) ((uk) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    wi6.D0().Y0();
                    break;
                }
                break;
            case 9:
                try {
                    bi9 currentListView = ((ck6) ((ak6) obj).a0).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 10:
                EditTextBoldCursor[] editTextBoldCursorArr = ((sm6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    bm.I3(editTextBoldCursorArr[0]);
                    break;
                }
                break;
            case 11:
                vm6 vm6Var = (vm6) obj;
                fd9 fd9Var = vm6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = vm6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    vm6Var.E.W1(editTextBoldCursor2);
                    fd9Var.getAnimatedDrawable().J(0, false, false);
                    fd9Var.d();
                    break;
                }
                break;
            case 12:
                ((fd9) obj).d();
                break;
            case 13:
                double currentTimeMillis = System.currentTimeMillis();
                cn6 cn6Var = (cn6) ((xz3) obj).b;
                double d = cn6Var.R;
                do6 do6Var = cn6Var.w;
                cn6Var.R = currentTimeMillis;
                int i4 = (int) (cn6Var.Q - (currentTimeMillis - d));
                cn6Var.Q = i4;
                if (i4 >= 1000) {
                    int i5 = i4 / 1000;
                    int i6 = i5 / 60;
                    int i7 = i5 - (i6 * 60);
                    do6Var.setTextSize(1, 13.0f);
                    int i8 = cn6Var.F;
                    if (i8 != 4 && i8 != 3 && i8 != 11) {
                        if (i8 == 2) {
                            do6Var.setText(wi6.a0(null, null, 2131744851, Integer.valueOf(i6), Integer.valueOf(i7)));
                            break;
                        }
                    } else {
                        do6Var.setText(wi6.a0(null, null, 2131752604, Integer.valueOf(i6), Integer.valueOf(i7)));
                        break;
                    }
                } else {
                    cn6Var.q();
                    int i9 = cn6Var.F;
                    if (i9 == 3 || i9 == 4 || i9 == 2 || i9 == 11) {
                        do6Var.setTextSize(1, 15.0f);
                        int i10 = cn6Var.F;
                        if (i10 == 4) {
                            do6Var.setText(wi6.M0(2131745767, null));
                        } else if (i10 == 15) {
                            do6Var.setText(wi6.M0(2131751403, null));
                        } else if (i10 == 11 || i10 == 3) {
                            do6Var.setText(wi6.M0(2131745766, null));
                        } else {
                            do6Var.setText(bm.I2(wi6.M0(2131745768, null), true, 0.0f, 0.0f));
                        }
                        int i11 = p0c.J9;
                        r1c.X(do6Var, i11, null);
                        do6Var.setTag(R.id.color_key_tag, Integer.valueOf(i11));
                        break;
                    }
                }
                break;
            case 14:
                double currentTimeMillis2 = System.currentTimeMillis();
                fo6 fo6Var = ((eo6) obj).b;
                double d2 = currentTimeMillis2 - fo6Var.e0;
                fo6Var.e0 = currentTimeMillis2;
                int i12 = (int) (fo6Var.c0 - d2);
                fo6Var.c0 = i12;
                if (i12 <= 1000) {
                    fo6Var.setProblemTextVisible(true);
                    fo6Var.w.setVisibility(8);
                    do6 do6Var2 = fo6Var.y;
                    if (do6Var2 != null) {
                        do6Var2.setVisibility(0);
                    }
                    fo6Var.s();
                    break;
                }
                break;
            case 15:
                double currentTimeMillis3 = System.currentTimeMillis();
                fo6 fo6Var2 = ((eo6) obj).b;
                double d3 = fo6Var2.d0;
                do6 do6Var3 = fo6Var2.w;
                fo6Var2.d0 = currentTimeMillis3;
                int i13 = (int) (fo6Var2.b0 - (currentTimeMillis3 - d3));
                fo6Var2.b0 = i13;
                if (i13 >= 1000) {
                    int i14 = i13 / 1000;
                    int i15 = i14 / 60;
                    int i16 = i14 - (i15 * 60);
                    int i17 = fo6Var2.j0;
                    if (i17 != 4 && i17 != 3 && i17 != 11) {
                        if (fo6Var2.i0 != 2 || (i17 != 2 && i17 != 17 && i17 != 16)) {
                            if (i17 == 2 || i17 == 17 || i17 == 16) {
                                do6Var3.setText(wi6.a0("SmsAvailableIn", null, 2131744852, Integer.valueOf(i15), Integer.valueOf(i16)));
                                break;
                            }
                        } else {
                            do6Var3.setText(wi6.a0("ResendSmsAvailableIn", null, 2131745708, Integer.valueOf(i15), Integer.valueOf(i16)));
                            break;
                        }
                    } else {
                        do6Var3.setText(wi6.a0("CallAvailableIn", null, 2131752605, Integer.valueOf(i15), Integer.valueOf(i16)));
                        break;
                    }
                } else {
                    fo6Var2.t();
                    int i18 = fo6Var2.j0;
                    if (i18 == 3 || i18 == 4 || i18 == 2 || i18 == 17 || i18 == 16 || i18 == 11) {
                        if (i18 == 4) {
                            do6Var3.setText(wi6.M0(2131745767, "RequestCallButton"));
                        } else if (i18 == 11 || i18 == 3) {
                            do6Var3.setText(wi6.M0(2131745766, null));
                        } else {
                            do6Var3.setText(wi6.M0(2131745765, "RequestSmsButton"));
                        }
                        int i19 = p0c.J9;
                        r1c.X(do6Var3, i19, null);
                        do6Var3.setTag(R.id.color_key_tag, Integer.valueOf(i19));
                        break;
                    }
                }
            case 16:
                ((hd5) obj).run();
                break;
            case 17:
                ((tq6) obj).q();
                break;
            case 18:
                as6 as6Var = (as6) obj;
                as6Var.k = false;
                as6Var.e();
                break;
            case 19:
                et6 et6Var = (et6) obj;
                if (et6Var.d) {
                    et6Var.e = true;
                    et6Var.r = false;
                    et6Var.f = 0.0f;
                    et6Var.h = SystemClock.uptimeMillis();
                    et6Var.invalidate();
                    break;
                }
                break;
            case 20:
                ((uv6) obj).d();
                break;
            case 21:
                vv6 vv6Var = (vv6) obj;
                if (!vv6Var.a) {
                    vv6Var.a = true;
                    vv6Var.b = null;
                    vv6Var.c = null;
                    ga5 ga5Var = vv6Var.d;
                    vv6Var.d = null;
                    if (ga5Var != null) {
                        ga5Var.run();
                        break;
                    }
                }
                break;
            case 22:
                cw6 cw6Var = (cw6) obj;
                try {
                    gx3 gx3Var = new gx3();
                    gx3Var.b = cw6Var;
                    Thread thread = new Thread(gx3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 23:
                ((z31) obj).f();
                break;
            case 24:
                ug7 ug7Var = (ug7) obj;
                if (ug7Var != null) {
                    ug7Var.a(null);
                    break;
                }
                break;
            case 25:
                xw7.e().k(xw7.X4, 0, (TLRPC.Document) obj, 7);
                break;
            case 26:
                ((q17) obj).n = -1;
                break;
            case 27:
                o87 o87Var = (o87) obj;
                o87Var.f();
                o87Var.e(true);
                break;
            case 28:
                final l97 l97Var = (l97) obj;
                boolean z2 = l97Var.K;
                boolean z3 = !z2;
                x48 x48Var = l97Var.e;
                k97 k97Var = l97Var.b;
                if (k97Var == null || x48Var == null) {
                    l97Var.Q = 0;
                    break;
                } else if (l97Var.N && (l1bVar = l97Var.M) != null && l1bVar.f && !z2) {
                    l97Var.Q = 0;
                    break;
                } else {
                    boolean g = l97Var.g();
                    if (z2) {
                        int computeVerticalScrollRange = k97Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - x48Var.h) + l97Var.s;
                        if (computeVerticalScrollRange <= 0 && l97Var.f.K() > 0 && (i = l97Var.Q) < 3) {
                            l97Var.Q = i + 1;
                            l97Var.o(true);
                            break;
                        }
                    } else {
                        f = (-l97Var.s) - bm.M(6.0f);
                    }
                    l97Var.Q = 0;
                    float f2 = l97Var.w;
                    float max = g ? -Math.max(0.0f, f2 - f) : Math.max(0.0f, f2 - f) + (-f2);
                    if (!z2 && !g) {
                        max += k97Var.computeVerticalScrollOffset();
                    }
                    final float f3 = max;
                    l1b l1bVar2 = l97Var.M;
                    if (l1bVar2 != null) {
                        l1bVar2.d();
                    }
                    l97Var.N = z3;
                    final float translationY = k97Var.getTranslationY();
                    final float f4 = l97Var.O;
                    float f5 = z2 ? 0.0f : 1.0f;
                    if (translationY == f3) {
                        l97Var.M = null;
                        num = Integer.valueOf(z2 ? 0 : 8);
                        if (l97Var.P && !z2) {
                            l97Var.P = false;
                            k97Var.setLayoutManager(l97Var.getNeededLayoutManager());
                            l97Var.K = true;
                            l97Var.o(true);
                        }
                    } else {
                        l1b l1bVar3 = new l1b(new to4(translationY));
                        m1b m1bVar = new m1b(f3);
                        m1bVar.a(1.0f);
                        m1bVar.b(550.0f);
                        l1bVar3.m = m1bVar;
                        l97Var.M = l1bVar3;
                        final float f6 = f5;
                        l1bVar3.b(new sv3() { // from class: c97
                            @Override // sv3
                            public final void a(l1b l1bVar4, float f7, float f8) {
                                l97 l97Var2 = l97.this;
                                l97Var2.b.setTranslationY(f7);
                                l97Var2.i();
                                float f9 = translationY;
                                l97Var2.O = bm.V1(f4, f6, (f7 - f9) / (f3 - f9));
                            }
                        });
                        if (!z2) {
                            l97Var.M.a(new f56(l97Var, z3, b2));
                        }
                        l97Var.M.a(new d97());
                        l97Var.M.h();
                    }
                    if (num != null && l97Var.getVisibility() != num.intValue()) {
                        l97Var.setVisibility(num.intValue());
                        break;
                    }
                }
                break;
            default:
                ((gb7) obj).setVisibility(8);
                break;
        }
    }
}
