// default package

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yob implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ upb b;

    public /* synthetic */ yob(upb upbVar, byte b) {
        this.a = b;
        this.b = upbVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        upb upbVar = this.b;
        switch (b) {
            case 0:
                mpb mpbVar = (mpb) obj;
                HashMap hashMap = upbVar.H;
                byte b2 = mpbVar.e;
                int i = mpbVar.f;
                long j = mpbVar.d;
                if (b2 == 0 && i > 0) {
                    HashMap hashMap2 = (HashMap) hashMap.get(Long.valueOf(j));
                    if (hashMap2 != null) {
                        hashMap2.remove(Integer.valueOf(i));
                        if (hashMap2.isEmpty()) {
                            hashMap.remove(Long.valueOf(j));
                            break;
                        }
                    }
                } else {
                    HashMap hashMap3 = upbVar.G[b2];
                    if (hashMap3 != null) {
                        hashMap3.remove(Long.valueOf(j));
                        break;
                    }
                }
                break;
            case 1:
                upbVar.f = (LongSparseIntArray) obj;
                break;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                upbVar.n = false;
                if (tL_stories_allStories == null) {
                    upbVar.p();
                    upbVar.V();
                    break;
                } else {
                    upbVar.a0(tL_stories_allStories, false, true, false);
                    upbVar.S(false);
                    upbVar.S(true);
                    break;
                }
        }
    }
}
