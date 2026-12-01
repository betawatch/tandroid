// default package

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xn0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ xn0(pt8 pt8Var, ri0 ri0Var, ohc ohcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = pt8Var;
        this.c = ri0Var;
        this.f = ohcVar;
        this.d = activity;
        this.g = inputStorePaymentPurpose;
        this.b = list;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.d;
        Object obj3 = this.f;
        Object obj4 = this.c;
        Object obj5 = this.b;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                gl.d3(new yn0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 0));
                break;
            case 1:
                gl.d3(new yn0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 1));
                break;
            case 2:
                fg7 fg7Var = (fg7) obj6;
                Activity activity = (Activity) obj5;
                hd hdVar = (hd) obj4;
                mi7 mi7Var = (mi7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                fg7Var.getClass();
                if (tL_error != null) {
                    gl.d3(new ce7((Object) fg7Var, (Object) mi7Var, (Object) activity, (Object) hdVar, (Object) tL_error, (Object) eVar, (Object) tL_channels_convertToGigagroup, (byte) 1));
                    break;
                } else {
                    if (activity != null) {
                        gl.d3(new re7(activity, hdVar, (byte) 0));
                    }
                    fg7Var.Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new te(mi7Var, (byte) 2));
                    break;
                }
            case 3:
                qq7 qq7Var = (qq7) obj6;
                qq7Var.getClass();
                gl.d3(new yn0((Object) qq7Var, tL_error, (TLObject) obj5, tLObject, obj4, obj3, obj2, obj, (byte) 8));
                break;
            case 4:
                gl.d3(new yn0(tLObject, (pt8) obj6, (ri0) obj4, (ohc) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 9));
                break;
            case 5:
                gl.d3(new yn0(tLObject, (pt8) obj6, (ri0) obj4, (ohc) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 10));
                break;
            case 6:
                final gac gacVar = (gac) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final eac eacVar = (eac) obj3;
                final ht htVar = (ht) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                gacVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_messages_translateResult)) {
                    final byte b2 = 1;
                    gl.d3(new Runnable() { // from class: p9c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            ht htVar2 = htVar;
                            eac eacVar2 = eacVar;
                            String str2 = str;
                            TL_stories.StoryItem storyItem2 = storyItem;
                            gac gacVar2 = gacVar;
                            gacVar2.getClass();
                            switch (b3) {
                                case 0:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    gacVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                    gacVar2.K.remove(eacVar2);
                                    htVar2.run();
                                    break;
                                default:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    gacVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                    gacVar2.K.remove(eacVar2);
                                    htVar2.run();
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        gl.d3(new ce7((Object) gacVar, (Object) storyItem, (Object) str, (Object) tL_textWithEntities, (Object) arrayList.get(0), (Object) eacVar, (Object) htVar, (byte) 22));
                        break;
                    } else {
                        final byte b3 = 0;
                        gl.d3(new Runnable() { // from class: p9c
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                ht htVar2 = htVar;
                                eac eacVar2 = eacVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                gac gacVar2 = gacVar;
                                gacVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        gacVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        gacVar2.K.remove(eacVar2);
                                        htVar2.run();
                                        break;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        gacVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        gacVar2.K.remove(eacVar2);
                                        htVar2.run();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
            default:
                gl.d3(new yn0(obj6, tL_error, (TLObject) obj5, (TLObject) obj4, obj3, (Object) tLObject, obj2, obj, (byte) 11));
                break;
        }
    }

    public /* synthetic */ xn0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
