// default package

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ vo0(ux8 ux8Var, qj0 qj0Var, vmc vmcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = ux8Var;
        this.c = qj0Var;
        this.f = vmcVar;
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
                bm.f3(new wo0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 0));
                break;
            case 1:
                bm.f3(new wo0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 1));
                break;
            case 2:
                oj7 oj7Var = (oj7) obj6;
                Activity activity = (Activity) obj5;
                de deVar = (de) obj4;
                tl7 tl7Var = (tl7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                oj7Var.getClass();
                if (tL_error != null) {
                    bm.f3(new hh7((Object) oj7Var, (Object) tl7Var, (Object) activity, (Object) deVar, (Object) tL_error, (Object) eVar, (Object) tL_channels_convertToGigagroup, (byte) 1));
                    break;
                } else {
                    if (activity != null) {
                        bm.f3(new yh7(activity, deVar, (byte) 0));
                    }
                    oj7Var.Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new pf(tl7Var, (byte) 2));
                    break;
                }
            case 3:
                eu7 eu7Var = (eu7) obj6;
                eu7Var.getClass();
                bm.f3(new wo0((Object) eu7Var, tL_error, (TLObject) obj5, tLObject, obj4, obj3, obj2, obj, (byte) 8));
                break;
            case 4:
                bm.f3(new wo0(tLObject, (ux8) obj6, (qj0) obj4, (vmc) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 9));
                break;
            case 5:
                bm.f3(new wo0(tLObject, (ux8) obj6, (qj0) obj4, (vmc) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 10));
                break;
            case 6:
                final lfc lfcVar = (lfc) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final jfc jfcVar = (jfc) obj3;
                final hu huVar = (hu) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                lfcVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_messages_translateResult)) {
                    final byte b2 = 1;
                    bm.f3(new Runnable() { // from class: tec
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            hu huVar2 = huVar;
                            jfc jfcVar2 = jfcVar;
                            String str2 = str;
                            TL_stories.StoryItem storyItem2 = storyItem;
                            lfc lfcVar2 = lfcVar;
                            lfcVar2.getClass();
                            switch (b3) {
                                case 0:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    lfcVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                    lfcVar2.L.remove(jfcVar2);
                                    huVar2.run();
                                    break;
                                default:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    lfcVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                    lfcVar2.L.remove(jfcVar2);
                                    huVar2.run();
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        bm.f3(new hh7((Object) lfcVar, (Object) storyItem, (Object) str, (Object) tL_textWithEntities, (Object) arrayList.get(0), (Object) jfcVar, (Object) huVar, (byte) 22));
                        break;
                    } else {
                        final byte b3 = 0;
                        bm.f3(new Runnable() { // from class: tec
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                hu huVar2 = huVar;
                                jfc jfcVar2 = jfcVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                lfc lfcVar2 = lfcVar;
                                lfcVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        lfcVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        lfcVar2.L.remove(jfcVar2);
                                        huVar2.run();
                                        break;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        lfcVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        lfcVar2.L.remove(jfcVar2);
                                        huVar2.run();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
            default:
                bm.f3(new wo0(obj6, tL_error, (TLObject) obj5, (TLObject) obj4, obj3, (Object) tLObject, obj2, obj, (byte) 11));
                break;
        }
    }

    public /* synthetic */ vo0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
