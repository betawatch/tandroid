// default package

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vdb implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ reb b;

    public /* synthetic */ vdb(reb rebVar, byte b) {
        this.a = b;
        this.b = rebVar;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        reb rebVar = this.b;
        switch (b) {
            case 0:
                keb kebVar = (keb) obj;
                HashMap hashMap = rebVar.H;
                byte b2 = kebVar.e;
                int i = kebVar.f;
                long j = kebVar.d;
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
                    HashMap hashMap3 = rebVar.G[b2];
                    if (hashMap3 != null) {
                        hashMap3.remove(Long.valueOf(j));
                        break;
                    }
                }
                break;
            case 1:
                rebVar.f = (LongSparseIntArray) obj;
                break;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                rebVar.n = false;
                if (tL_stories_allStories == null) {
                    rebVar.p();
                    rebVar.V();
                    break;
                } else {
                    rebVar.a0(tL_stories_allStories, false, true, false);
                    rebVar.S(false);
                    rebVar.S(true);
                    break;
                }
        }
    }
}
