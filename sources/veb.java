// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class veb implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject h;
    public final /* synthetic */ TLObject n;
    public final /* synthetic */ Object r;

    public /* synthetic */ veb(tfb tfbVar, boolean[] zArr, TL_stars.StarGift starGift, boolean z, boolean z2, long j, TLRPC.TL_textWithEntities tL_textWithEntities, ula ulaVar) {
        this.e = tfbVar;
        this.f = zArr;
        this.h = starGift;
        this.b = z;
        this.d = z2;
        this.c = j;
        this.n = tL_textWithEntities;
        this.r = ulaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        TL_stories.StoryItem storyItem;
        TLRPC.InputGroupCall inputGroupCall;
        byte b = this.a;
        Object obj = this.r;
        TLObject tLObject = this.n;
        TLObject tLObject2 = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        int i3 = 0;
        switch (b) {
            case 0:
                ((boolean[]) obj2)[0] = true;
                ((tfb) obj3).g((TL_stars.StarGift) tLObject2, this.b, this.d, this.c, (TLRPC.TL_textWithEntities) tLObject, (ula) obj);
                break;
            default:
                nub nubVar = (nub) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                rhd rhdVar = (rhd) tLObject2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) tLObject;
                ubb ubbVar = (ubb) obj;
                ta3 ta3Var = nubVar.a;
                int i4 = nubVar.c;
                if (!(tLObject3 instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STORY_LIVE_ALREADY_")) {
                            qsb qsbVar = nubVar.u0;
                            if (qsbVar != null) {
                                new w51(qsbVar.c, ta3Var).g0(tL_error, true);
                                ubbVar.run();
                                break;
                            }
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ta3Var, nubVar.b);
                            String M0 = oo6.M0(2131748465, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            dfVar.X = oo6.M0(2131748466, null);
                            w50.v(null, 2131747396, alertDialog$Builder, null);
                            break;
                        }
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject3;
                    wp7.w1(i4).f4(updates, false);
                    stb stbVar = nubVar.F0;
                    if (stbVar != null) {
                        stbVar.destroy(true, null);
                    }
                    ArrayList z0 = wp7.z0(updates, cec.class);
                    int size = z0.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size) {
                            Object obj4 = z0.get(i5);
                            i5++;
                            cec cecVar = (cec) obj4;
                            i = i3;
                            if (cecVar.random_id == rhdVar.random_id) {
                                i2 = cecVar.id;
                            } else {
                                i3 = i;
                            }
                        } else {
                            i = i3;
                            i2 = -1;
                        }
                    }
                    ArrayList z02 = wp7.z0(updates, bec.class);
                    int size2 = z02.size();
                    int i6 = i;
                    while (i6 < size2) {
                        Object obj5 = z02.get(i6);
                        i6++;
                        TL_stories.StoryItem storyItem2 = ((bec) obj5).story;
                        if (storyItem2 != null && (storyItem2.id == i2 || i2 == -1)) {
                            storyItem = storyItem2;
                            if (storyItem != null) {
                                TLRPC.MessageMedia messageMedia = storyItem.media;
                                if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                                    inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                                    if (inputGroupCall != null) {
                                        wm6 wm6Var = wm6.Q;
                                        if (wm6Var != null) {
                                            wm6Var.h();
                                            if (wm6.Q != null) {
                                                wm6.Q = null;
                                                q28 f = q28.f(i4);
                                                Object[] objArr = new Object[1];
                                                objArr[i] = Long.valueOf(wm6.Q.j());
                                                f.k(q28.H2, objArr);
                                            }
                                        }
                                        an.i3(new sn3(nubVar, this.b, storyItem, this.c, inputGroupCall, this.d), 100L);
                                        break;
                                    }
                                }
                            }
                            inputGroupCall = null;
                            if (inputGroupCall != null) {
                            }
                        }
                    }
                    storyItem = null;
                    if (storyItem != null) {
                    }
                    inputGroupCall = null;
                    if (inputGroupCall != null) {
                    }
                }
                break;
        }
    }

    public /* synthetic */ veb(nub nubVar, TLObject tLObject, rhd rhdVar, boolean z, long j, boolean z2, TLRPC.TL_error tL_error, ubb ubbVar) {
        this.e = nubVar;
        this.f = tLObject;
        this.h = rhdVar;
        this.b = z;
        this.c = j;
        this.d = z2;
        this.n = tL_error;
        this.r = ubbVar;
    }
}
