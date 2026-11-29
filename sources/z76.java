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
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z76(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        int i;
        qsa qsaVar;
        byte b = this.a;
        Integer num = null;
        byte b2 = 2;
        Object obj = this.b;
        switch (b) {
            case 0:
                a86 a86Var = (a86) obj;
                w29 w29Var = a86Var.d;
                if (w29Var != null) {
                    a86Var.i0(w29Var.getCurrentLink());
                    break;
                }
                break;
            case 1:
                DictationAsr.k0((un3) ((wn3) obj).b, false, new qa6());
                break;
            case 2:
                va6 va6Var = (va6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = va6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    ua6 ua6Var = (ua6) obj2;
                    if (ua6Var.b && uptimeMillis - ua6Var.c > 5000) {
                        arrayList.remove(ua6Var);
                        va6Var.removeView(ua6Var);
                    }
                }
                z76 z76Var = va6Var.h;
                va6Var.removeCallbacks(z76Var);
                if (!arrayList.isEmpty()) {
                    va6Var.postDelayed(z76Var, 500L);
                    break;
                }
                break;
            case 3:
                ob6 ob6Var = (ob6) obj;
                ArrayList arrayList3 = ob6Var.s;
                z76 z76Var2 = ob6Var.F;
                if (z76Var2 != null) {
                    hm.r(z76Var2);
                    ob6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(ob6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    nb6 nb6Var = (nb6) arrayList3.get(size2);
                    ArrayList arrayList4 = nb6Var.f;
                    int size3 = arrayList4.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size3) {
                            Object obj3 = arrayList4.get(i3);
                            i3++;
                            mb6 mb6Var = (mb6) obj3;
                            long j = mb6Var.g;
                            if (j <= 0 || currentTime - mb6Var.d > xh5.b(nb6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new k13(ob6Var, (byte) 29));
                ob6Var.n.O(true);
                ob6Var.t(true);
                ob6Var.l();
                break;
            case 4:
                xg8 xg8Var = ((zb6) obj).e.a;
                if (xg8Var != null) {
                    xg8Var.e();
                    break;
                }
                break;
            case 5:
                ((SurfaceTexture) obj).release();
                break;
            case 6:
                if (!((nd6) ((al) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    nd6.D0().Y0();
                    break;
                }
                break;
            case 7:
                try {
                    u99 currentListView = ((te6) ((re6) obj).p0).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 8:
                EditTextBoldCursor[] editTextBoldCursorArr = ((ih6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    hm.E3(editTextBoldCursorArr[0]);
                    break;
                }
                break;
            case 9:
                mh6 mh6Var = (mh6) obj;
                t49 t49Var = mh6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = mh6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    mh6Var.E.M1(editTextBoldCursor2);
                    t49Var.getAnimatedDrawable().I(0, false, false);
                    t49Var.d();
                    break;
                }
                break;
            case 10:
                ((t49) obj).d();
                break;
            case 11:
                double currentTimeMillis = System.currentTimeMillis();
                th6 th6Var = (th6) ((by3) obj).b;
                double d = th6Var.R;
                si6 si6Var = th6Var.w;
                th6Var.R = currentTimeMillis;
                int i4 = (int) (th6Var.Q - (currentTimeMillis - d));
                th6Var.Q = i4;
                if (i4 >= 1000) {
                    int i5 = i4 / 1000;
                    int i6 = i5 / 60;
                    int i7 = i5 - (i6 * 60);
                    si6Var.setTextSize(1, 13.0f);
                    int i8 = th6Var.F;
                    if (i8 != 4 && i8 != 3 && i8 != 11) {
                        if (i8 == 2) {
                            si6Var.setText(nd6.a0(null, null, 2131744992, Integer.valueOf(i6), Integer.valueOf(i7)));
                            break;
                        }
                    } else {
                        si6Var.setText(nd6.a0(null, null, 2131752578, Integer.valueOf(i6), Integer.valueOf(i7)));
                        break;
                    }
                } else {
                    th6Var.q();
                    int i9 = th6Var.F;
                    if (i9 == 3 || i9 == 4 || i9 == 2 || i9 == 11) {
                        si6Var.setTextSize(1, 15.0f);
                        int i10 = th6Var.F;
                        if (i10 == 4) {
                            si6Var.setText(nd6.M0(2131745872, null));
                        } else if (i10 == 15) {
                            si6Var.setText(nd6.M0(2131751380, null));
                        } else if (i10 == 11 || i10 == 3) {
                            si6Var.setText(nd6.M0(2131745871, null));
                        } else {
                            si6Var.setText(hm.E2(nd6.M0(2131745873, null), true, 0.0f, 0.0f));
                        }
                        int i11 = brb.P9;
                        asb.X(si6Var, i11, null);
                        si6Var.setTag(R.id.color_key_tag, Integer.valueOf(i11));
                        break;
                    }
                }
                break;
            case 12:
                double currentTimeMillis2 = System.currentTimeMillis();
                vi6 vi6Var = ((ui6) obj).b;
                double d2 = currentTimeMillis2 - vi6Var.e0;
                vi6Var.e0 = currentTimeMillis2;
                int i12 = (int) (vi6Var.c0 - d2);
                vi6Var.c0 = i12;
                if (i12 <= 1000) {
                    vi6Var.setProblemTextVisible(true);
                    vi6Var.w.setVisibility(8);
                    si6 si6Var2 = vi6Var.y;
                    if (si6Var2 != null) {
                        si6Var2.setVisibility(0);
                    }
                    vi6Var.s();
                    break;
                }
                break;
            case 13:
                double currentTimeMillis3 = System.currentTimeMillis();
                vi6 vi6Var2 = ((ui6) obj).b;
                double d3 = vi6Var2.d0;
                si6 si6Var3 = vi6Var2.w;
                vi6Var2.d0 = currentTimeMillis3;
                int i13 = (int) (vi6Var2.b0 - (currentTimeMillis3 - d3));
                vi6Var2.b0 = i13;
                if (i13 >= 1000) {
                    int i14 = i13 / 1000;
                    int i15 = i14 / 60;
                    int i16 = i14 - (i15 * 60);
                    int i17 = vi6Var2.j0;
                    if (i17 != 4 && i17 != 3 && i17 != 11) {
                        if (vi6Var2.i0 != 2 || (i17 != 2 && i17 != 17 && i17 != 16)) {
                            if (i17 == 2 || i17 == 17 || i17 == 16) {
                                si6Var3.setText(nd6.a0("SmsAvailableIn", null, 2131744993, Integer.valueOf(i15), Integer.valueOf(i16)));
                                break;
                            }
                        } else {
                            si6Var3.setText(nd6.a0("ResendSmsAvailableIn", null, 2131745814, Integer.valueOf(i15), Integer.valueOf(i16)));
                            break;
                        }
                    } else {
                        si6Var3.setText(nd6.a0("CallAvailableIn", null, 2131752579, Integer.valueOf(i15), Integer.valueOf(i16)));
                        break;
                    }
                } else {
                    vi6Var2.t();
                    int i18 = vi6Var2.j0;
                    if (i18 == 3 || i18 == 4 || i18 == 2 || i18 == 17 || i18 == 16 || i18 == 11) {
                        if (i18 == 4) {
                            si6Var3.setText(nd6.M0(2131745872, "RequestCallButton"));
                        } else if (i18 == 11 || i18 == 3) {
                            si6Var3.setText(nd6.M0(2131745871, null));
                        } else {
                            si6Var3.setText(nd6.M0(2131745870, "RequestSmsButton"));
                        }
                        int i19 = brb.P9;
                        asb.X(si6Var3, i19, null);
                        si6Var3.setTag(R.id.color_key_tag, Integer.valueOf(i19));
                        break;
                    }
                }
            case 14:
                ((y75) obj).run();
                break;
            case 15:
                ((hl6) obj).q();
                break;
            case 16:
                jm6 jm6Var = (jm6) obj;
                jm6Var.k = false;
                jm6Var.c();
                break;
            case 17:
                gn6 gn6Var = (gn6) obj;
                if (gn6Var.d) {
                    gn6Var.e = true;
                    gn6Var.r = false;
                    gn6Var.f = 0.0f;
                    gn6Var.h = SystemClock.uptimeMillis();
                    gn6Var.invalidate();
                    break;
                }
                break;
            case 18:
                ((jq6) obj).d();
                break;
            case 19:
                qq6 qq6Var = (qq6) obj;
                try {
                    e14 e14Var = new e14();
                    e14Var.b = qq6Var;
                    Thread thread = new Thread(e14Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 20:
                ((t31) obj).f();
                break;
            case 21:
                fb7 fb7Var = (fb7) obj;
                if (fb7Var != null) {
                    fb7Var.a(null);
                    break;
                }
                break;
            case 22:
                op7.e().k(op7.S4, 0, (TLRPC.Document) obj, 7);
                break;
            case 23:
                ((ew6) obj).n = -1;
                break;
            case 24:
                b37 b37Var = (b37) obj;
                b37Var.f();
                b37Var.e(true);
                break;
            case 25:
                final z37 z37Var = (z37) obj;
                boolean z = z37Var.K;
                boolean z2 = !z;
                ax7 ax7Var = z37Var.e;
                y37 y37Var = z37Var.b;
                if (y37Var == null || ax7Var == null) {
                    z37Var.Q = 0;
                    break;
                } else if (z37Var.N && (qsaVar = z37Var.M) != null && qsaVar.f && !z) {
                    z37Var.Q = 0;
                    break;
                } else {
                    boolean g = z37Var.g();
                    if (z) {
                        int computeVerticalScrollRange = y37Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - ax7Var.h) + z37Var.s;
                        if (computeVerticalScrollRange <= 0 && z37Var.f.K() > 0 && (i = z37Var.Q) < 3) {
                            z37Var.Q = i + 1;
                            z37Var.o(true);
                            break;
                        }
                    } else {
                        f = (-z37Var.s) - hm.L(6.0f);
                    }
                    z37Var.Q = 0;
                    float f2 = z37Var.w;
                    float max = g ? -Math.max(0.0f, f2 - f) : Math.max(0.0f, f2 - f) + (-f2);
                    if (!z && !g) {
                        max += y37Var.computeVerticalScrollOffset();
                    }
                    final float f3 = max;
                    qsa qsaVar2 = z37Var.M;
                    if (qsaVar2 != null) {
                        qsaVar2.d();
                    }
                    z37Var.N = z2;
                    final float translationY = y37Var.getTranslationY();
                    final float f4 = z37Var.O;
                    float f5 = z ? 0.0f : 1.0f;
                    if (translationY == f3) {
                        z37Var.M = null;
                        num = Integer.valueOf(z ? 0 : 8);
                        if (z37Var.P && !z) {
                            z37Var.P = false;
                            y37Var.setLayoutManager(z37Var.getNeededLayoutManager());
                            z37Var.K = true;
                            z37Var.o(true);
                        }
                    } else {
                        qsa qsaVar3 = new qsa(new bm4(translationY));
                        rsa rsaVar = new rsa(f3);
                        rsaVar.a(1.0f);
                        rsaVar.b(550.0f);
                        qsaVar3.m = rsaVar;
                        z37Var.M = qsaVar3;
                        final float f6 = f5;
                        qsaVar3.b(new zt3() { // from class: q37
                            @Override // zt3
                            public final void a(qsa qsaVar4, float f7, float f8) {
                                z37 z37Var2 = z37.this;
                                z37Var2.b.setTranslationY(f7);
                                z37Var2.i();
                                float f9 = translationY;
                                z37Var2.O = hm.R1(f4, f6, (f7 - f9) / (f3 - f9));
                            }
                        });
                        if (!z) {
                            z37Var.M.a(new b06(z37Var, z2, b2));
                        }
                        z37Var.M.a(new r37());
                        z37Var.M.h();
                    }
                    if (num != null && z37Var.getVisibility() != num.intValue()) {
                        z37Var.setVisibility(num.intValue());
                        break;
                    }
                }
                break;
            case 26:
                ((n22) obj).setVisibility(8);
                break;
            case 27:
                cz7 cz7Var = (cz7) obj;
                cz7Var.z0 = true;
                cz7Var.s();
                break;
            case 28:
                ((n77) ((z57) obj).T).n.f();
                break;
            default:
                ((v77) obj).a();
                break;
        }
    }
}
