// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.ScreenCapturerAndroid;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w0a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ve2 ve2Var = ((d1a) obj).F;
                if (ve2Var != null) {
                    ve2Var.k();
                    break;
                }
                break;
            case 1:
                c1a c1aVar = (c1a) obj;
                c1aVar.N = null;
                if (c1aVar.U != null) {
                    c1aVar.O = true;
                    View view = c1aVar.W;
                    if (view != null) {
                        try {
                            view.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    b0a b0aVar = c1aVar.U;
                    d1a d1aVar = c1aVar.a;
                    bf2 bf2Var = d1aVar.E;
                    ve2 ve2Var2 = d1aVar.F;
                    b0aVar.getClass();
                    if (bf2Var != null && ve2Var2 != null) {
                        ve2Var2.k0(bf2Var, b0aVar.b);
                        break;
                    }
                } else if (c1aVar.Q != null) {
                    c1aVar.O = true;
                    View view2 = c1aVar.W;
                    if (view2 != null) {
                        try {
                            view2.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                    }
                    c1aVar.g(c1aVar.Q, true);
                    ji6 ji6Var = c1aVar.M;
                    if (ji6Var != null) {
                        ji6Var.e(true);
                        break;
                    }
                }
                break;
            case 2:
                j2a j2aVar = (j2a) obj;
                if (j2aVar.k0 && j2aVar.l0() != j2aVar.o0) {
                    j2aVar.r0("on screen, settled after start", true);
                    break;
                }
                break;
            case 3:
                ((tn3) obj).invalidate();
                break;
            case 4:
                ulc ulcVar = ((ulc[]) obj)[0];
                if (ulcVar != null) {
                    ulcVar.b();
                    break;
                }
                break;
            case 5:
                be1 be1Var = (be1) obj;
                if (be1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) be1Var.getParent()).removeView(be1Var);
                    break;
                }
                break;
            case 6:
                ((n6a) obj).a.C(false);
                break;
            case 7:
                q6a q6aVar = ((p6a) obj).a;
                if (!q6aVar.w && q6aVar.Y != null) {
                    pj4.b("[LivePlayer] stream asks to rejoin");
                    q6aVar.a0 = true;
                    q6aVar.n();
                    break;
                }
                break;
            case 8:
                x6a x6aVar = ((v6a) obj).a;
                if (!x6aVar.w && x6aVar.R != null) {
                    pj4.b("[LivePlayer] stream asks to rejoin");
                    x6aVar.K();
                    break;
                }
                break;
            case 9:
                yl6 yl6Var = ((w6a) obj).a.b0;
                if (yl6Var != null) {
                    yl6Var.run();
                    break;
                }
                break;
            case 10:
                v7a v7aVar = ((s7a) obj).h;
                zt8 zt8Var = v7aVar.a;
                if (zt8Var != null) {
                    zt8Var.e();
                }
                u7a u7aVar = v7aVar.f;
                if (u7aVar != null) {
                    u7aVar.a();
                    break;
                }
                break;
            case 11:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.l0();
                break;
            case 12:
                ((ScreenCapturerAndroid) obj).updateVirtualDisplay();
                break;
            case 13:
                bp5 bp5Var = (bp5) obj;
                bp5Var.dismiss();
                l21.u(bp5Var.getContext(), on6.M0(2131746224, null));
                break;
            case 14:
                rca rcaVar = (rca) obj;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = rcaVar.d;
                kj4.H(i).z(arrayList);
                kj4.H(i).R(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    kj4.H(i);
                    if (kj4.O(((ug7) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((ug7) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    kj4.H(i);
                    if (!kj4.O(((ug7) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((ug7) arrayList2.get(i3));
                    }
                }
                cm.f3(new es9(rcaVar, arrayList3, arrayList4, (byte) 16));
                break;
            case 15:
                ((uca) obj).invalidateSelf();
                break;
            case 16:
                ((fda) obj).f.setVisibility(8);
                break;
            case 17:
                ((io3) obj).r();
                break;
            case 18:
                lea leaVar = (lea) obj;
                ArrayList arrayList5 = leaVar.f;
                if (!arrayList5.isEmpty()) {
                    leaVar.getMessagesController().Y3(arrayList5, null, null, false, 0);
                    arrayList5.clear();
                    break;
                }
                break;
            case 19:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((sf8) obj).c;
                Runnable runnable = secretMediaViewer.q0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.q0 = null;
                    break;
                }
                break;
            case 20:
                zea zeaVar = (zea) ((it8) obj).b;
                zeaVar.U = true;
                zeaVar.R.invalidate();
                zeaVar.c.invalidate();
                break;
            case 21:
                ((cfa) obj).k();
                break;
            case 22:
                bf2 bf2Var2 = ((qfa) obj).n;
                if (bf2Var2 != null) {
                    bf2Var2.invalidate();
                    break;
                }
                break;
            case 23:
                vfa vfaVar = (vfa) obj;
                vfaVar.q = false;
                vfaVar.b.run();
                break;
            case 24:
                cm.S3(((zga) obj).c, true, true);
                break;
            case 25:
                ksc kscVar = ((wia) obj).c2;
                if (kscVar != null) {
                    kscVar.O(true);
                    break;
                }
                break;
            case 26:
                ((pia) obj).a();
                break;
            case 27:
                ((pja) obj).f();
                break;
            case 28:
                new m09(((qka) obj).d.O.f, 14, false).show();
                break;
            default:
                int i4 = uka.f0;
                new m09(((uka) obj).O.f, 14, false).show();
                break;
        }
    }
}
