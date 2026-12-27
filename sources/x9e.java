// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x9e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ x9e(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        pie pieVar;
        s63 s63Var;
        int i;
        TLRPC.WallPaperSettings wallPaperSettings;
        boolean z;
        TLRPC.WallPaperSettings wallPaperSettings2;
        TLRPC.WallPaperSettings wallPaperSettings3;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((TwoStepVerificationActivity) this.c).v0((byte[]) this.d, this.b);
                return;
            case 1:
                ((VideoCapturerDevice) this.c).lambda$init$4(this.b, (String) this.d);
                return;
            case 2:
                qie qieVar = (qie) this.c;
                boolean z2 = this.b;
                pie pieVar2 = (pie) this.d;
                try {
                    synchronized (qieVar.e) {
                        if (!qieVar.g || !z2) {
                            while (true) {
                                synchronized (qieVar.e) {
                                    pieVar = (pie) qieVar.f.poll();
                                }
                                if (pieVar == null) {
                                    pieVar2.run();
                                } else {
                                    pieVar.run();
                                }
                            }
                        }
                    }
                    return;
                } catch (Exception e) {
                    qieVar.b(e);
                    return;
                }
            case 3:
                eke ekeVar = (eke) this.c;
                kqb[] kqbVarArr = (kqb[]) this.d;
                boolean z3 = this.b;
                kqb kqbVar = ekeVar.b;
                if (kqbVar == kqbVarArr[0]) {
                    if (z3 && (s63Var = kqbVar.f) != null && (DictationAsr.S((xs3) s63Var.b) || DictationAsr.N((xs3) kqbVar.f.b))) {
                        ekeVar.h();
                    }
                    ekeVar.a.a();
                    return;
                }
                return;
            case 4:
                moe moeVar = (moe) this.c;
                boolean z4 = this.b;
                zt3 zt3Var = (zt3) this.d;
                ioe ioeVar = moeVar.r;
                if (ioeVar != null) {
                    ioeVar.detachCurrent();
                    moeVar.r.d(z4);
                }
                if (zt3Var != null) {
                    zt3Var.run();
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
                if (tLObject instanceof qgc) {
                    qgc qgcVar = (qgc) tLObject;
                    wallpapersListActivity.g0.clear();
                    hashMap2.clear();
                    char c = 2;
                    boolean z7 = true;
                    if (z6 != 1 && z6 != 2) {
                        arrayList2.clear();
                        hashMap.clear();
                        arrayList.clear();
                        arrayList.addAll(qgcVar.wallpapers);
                        arrayList2.addAll(wallpapersListActivity.f0);
                    }
                    int size = qgcVar.wallpapers.size();
                    int i2 = 0;
                    while (i2 < size) {
                        TLRPC.WallPaper wallPaper = qgcVar.wallpapers.get(i2);
                        if (!"fqv01SQemVIBAAAApND8LDRUhRU".equals(wallPaper.slug)) {
                            if ((wallPaper instanceof TLRPC.TL_wallPaper) && !(wallPaper.document instanceof TLRPC.TL_documentEmpty)) {
                                hashMap.put(wallPaper.slug, wallPaper);
                                if (wallPaper.pattern && (document = wallPaper.document) != null && !hashMap2.containsKey(Long.valueOf(document.id))) {
                                    wallpapersListActivity.g0.add(wallPaper);
                                    hashMap2.put(Long.valueOf(wallPaper.document.id), wallPaper);
                                }
                                if (z6 != z7 && ((!(z = wallPaper.pattern) || ((wallPaperSettings3 = wallPaper.settings) != null && wallPaperSettings3.background_color != 0)) && ((z6 != c || z) && (fqd.I.o() || (wallPaperSettings2 = wallPaper.settings) == null || wallPaperSettings2.intensity >= 0)))) {
                                    arrayList2.add(wallPaper);
                                }
                            } else if (wallPaper.settings.background_color != 0 && (fqd.I.o() || (wallPaperSettings = wallPaper.settings) == null || wallPaperSettings.intensity >= 0)) {
                                TLRPC.WallPaperSettings wallPaperSettings4 = wallPaper.settings;
                                int i3 = wallPaperSettings4.second_background_color;
                                r1f r1fVar = (i3 == 0 || (i = wallPaperSettings4.third_background_color) == 0) ? new r1f(wallPaperSettings4.background_color, i3, wallPaperSettings4.rotation, null) : new r1f(wallPaperSettings4.background_color, i3, i, wallPaperSettings4.fourth_background_color, null);
                                r1fVar.a = wallPaper.slug;
                                r1fVar.h = wallPaperSettings4.intensity / 100.0f;
                                r1fVar.f = an.u1(wallPaperSettings4.rotation, false);
                                r1fVar.k = wallPaper;
                                arrayList2.add(r1fVar);
                            }
                        }
                        i2++;
                        c = 2;
                        z7 = true;
                    }
                    wallpapersListActivity.J0();
                    wallpapersListActivity.getMessagesStorage().u1(1, qgcVar.wallpapers);
                }
                df dfVar = wallpapersListActivity.P;
                if (dfVar != null) {
                    dfVar.dismiss();
                    if (z5) {
                        return;
                    }
                    wallpapersListActivity.J.E0(0);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ x9e(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
