// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zdf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zdf(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        omf omfVar;
        qg2 qg2Var;
        int i;
        nbd nbdVar;
        boolean z;
        nbd nbdVar2;
        nbd nbdVar3;
        dsb dsbVar;
        switch (this.a) {
            case 0:
                ((TwoStepVerificationActivity) this.c).v0((byte[]) this.d, this.b);
                return;
            case 1:
                ((VideoCapturerDevice) this.c).lambda$init$4(this.b, (String) this.d);
                return;
            case 2:
                pmf pmfVar = (pmf) this.c;
                boolean z2 = this.b;
                omf omfVar2 = (omf) this.d;
                try {
                    synchronized (pmfVar.e) {
                        if (!pmfVar.g || !z2) {
                            while (true) {
                                synchronized (pmfVar.e) {
                                    omfVar = (omf) pmfVar.f.poll();
                                }
                                if (omfVar == null) {
                                    omfVar2.run();
                                } else {
                                    omfVar.run();
                                }
                            }
                        }
                    }
                    return;
                } catch (Exception e) {
                    pmfVar.b(e);
                    return;
                }
            case 3:
                cof cofVar = (cof) this.c;
                j5b[] j5bVarArr = (j5b[]) this.d;
                boolean z3 = this.b;
                j5b j5bVar = cofVar.b;
                if (j5bVar == j5bVarArr[0]) {
                    if (z3 && (qg2Var = j5bVar.f) != null && (DictationAsr.R((ym3) qg2Var.b) || DictationAsr.M((ym3) j5bVar.f.b))) {
                        cofVar.l();
                    }
                    cofVar.a.a();
                    return;
                }
                return;
            case 4:
                qsf qsfVar = (qsf) this.c;
                boolean z4 = this.b;
                bo3 bo3Var = (bo3) this.d;
                lsf lsfVar = qsfVar.r;
                if (lsfVar != null) {
                    lsfVar.detachCurrent();
                    qsfVar.r.d(z4);
                }
                if (bo3Var != null) {
                    bo3Var.run();
                    return;
                }
                return;
            case 5:
                ((VoIPService) this.c).lambda$startConferenceGroupCall$55((ArrayList) this.d, this.b);
                return;
            default:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z5 = this.b;
                ArrayList arrayList = wallpapersListActivity.b0;
                HashMap hashMap = wallpapersListActivity.c0;
                boolean z6 = wallpapersListActivity.r;
                HashMap hashMap2 = wallpapersListActivity.h0;
                ArrayList arrayList2 = wallpapersListActivity.e0;
                if (tLObject instanceof qfd) {
                    qfd qfdVar = (qfd) tLObject;
                    wallpapersListActivity.g0.clear();
                    hashMap2.clear();
                    char c = 2;
                    boolean z7 = true;
                    if (z6 != 1 && z6 != 2) {
                        arrayList2.clear();
                        hashMap.clear();
                        arrayList.clear();
                        arrayList.addAll(qfdVar.wallpapers);
                        arrayList2.addAll(wallpapersListActivity.f0);
                    }
                    int size = qfdVar.wallpapers.size();
                    int i2 = 0;
                    while (i2 < size) {
                        mbd mbdVar = qfdVar.wallpapers.get(i2);
                        if (!"fqv01SQemVIBAAAApND8LDRUhRU".equals(mbdVar.slug)) {
                            if ((mbdVar instanceof qbd) && !(mbdVar.document instanceof ssb)) {
                                hashMap.put(mbdVar.slug, mbdVar);
                                if (mbdVar.pattern && (dsbVar = mbdVar.document) != null && !hashMap2.containsKey(Long.valueOf(dsbVar.id))) {
                                    wallpapersListActivity.g0.add(mbdVar);
                                    hashMap2.put(Long.valueOf(mbdVar.document.id), mbdVar);
                                }
                                if (z6 != z7 && ((!(z = mbdVar.pattern) || ((nbdVar3 = mbdVar.settings) != null && nbdVar3.background_color != 0)) && ((z6 != c || z) && (eve.I.o() || (nbdVar2 = mbdVar.settings) == null || nbdVar2.intensity >= 0)))) {
                                    arrayList2.add(mbdVar);
                                }
                            } else if (mbdVar.settings.background_color != 0 && (eve.I.o() || (nbdVar = mbdVar.settings) == null || nbdVar.intensity >= 0)) {
                                nbd nbdVar4 = mbdVar.settings;
                                int i3 = nbdVar4.second_background_color;
                                b5g b5gVar = (i3 == 0 || (i = nbdVar4.third_background_color) == 0) ? new b5g(nbdVar4.background_color, i3, nbdVar4.rotation, null) : new b5g(nbdVar4.background_color, i3, i, nbdVar4.fourth_background_color, null);
                                b5gVar.a = mbdVar.slug;
                                b5gVar.h = nbdVar4.intensity / 100.0f;
                                b5gVar.f = pm.u1(nbdVar4.rotation, false);
                                b5gVar.k = mbdVar;
                                arrayList2.add(b5gVar);
                            }
                        }
                        i2++;
                        c = 2;
                        z7 = true;
                    }
                    wallpapersListActivity.J0();
                    wallpapersListActivity.getMessagesStorage().v1(1, qfdVar.wallpapers);
                }
                bf bfVar = wallpapersListActivity.P;
                if (bfVar != null) {
                    bfVar.dismiss();
                    if (z5) {
                        return;
                    }
                    wallpapersListActivity.J.E0(0);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ zdf(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
