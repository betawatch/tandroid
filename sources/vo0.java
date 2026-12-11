// default package

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ vo0(ow8 ow8Var, qj0 qj0Var, qkc qkcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = ow8Var;
        this.c = qj0Var;
        this.f = qkcVar;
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
                am.f3(new wo0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 0));
                break;
            case 1:
                am.f3(new wo0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 1));
                break;
            case 2:
                li7 li7Var = (li7) obj6;
                Activity activity = (Activity) obj5;
                ce ceVar = (ce) obj4;
                qk7 qk7Var = (qk7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                li7Var.getClass();
                if (tL_error != null) {
                    am.f3(new eg7((Object) li7Var, (Object) qk7Var, (Object) activity, (Object) ceVar, (Object) tL_error, (Object) eVar, (Object) tL_channels_convertToGigagroup, (byte) 1));
                    break;
                } else {
                    if (activity != null) {
                        am.f3(new vg7(activity, ceVar, (byte) 0));
                    }
                    li7Var.Z3((TLRPC.Updates) tLObject, false);
                    am.f3(new of(qk7Var, (byte) 2));
                    break;
                }
            case 3:
                bt7 bt7Var = (bt7) obj6;
                bt7Var.getClass();
                am.f3(new wo0((Object) bt7Var, tL_error, (TLObject) obj5, tLObject, obj4, obj3, obj2, obj, (byte) 8));
                break;
            case 4:
                am.f3(new wo0(tLObject, (ow8) obj6, (qj0) obj4, (qkc) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 9));
                break;
            case 5:
                am.f3(new wo0(tLObject, (ow8) obj6, (qj0) obj4, (qkc) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 10));
                break;
            case 6:
                final hdc hdcVar = (hdc) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final fdc fdcVar = (fdc) obj3;
                final gu guVar = (gu) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                hdcVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_messages_translateResult)) {
                    final byte b2 = 1;
                    am.f3(new Runnable() { // from class: pcc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            gu guVar2 = guVar;
                            fdc fdcVar2 = fdcVar;
                            String str2 = str;
                            TL_stories.StoryItem storyItem2 = storyItem;
                            hdc hdcVar2 = hdcVar;
                            hdcVar2.getClass();
                            switch (b3) {
                                case 0:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    hdcVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                    hdcVar2.L.remove(fdcVar2);
                                    guVar2.run();
                                    break;
                                default:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    hdcVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                    hdcVar2.L.remove(fdcVar2);
                                    guVar2.run();
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        am.f3(new eg7((Object) hdcVar, (Object) storyItem, (Object) str, (Object) tL_textWithEntities, (Object) arrayList.get(0), (Object) fdcVar, (Object) guVar, (byte) 22));
                        break;
                    } else {
                        final byte b3 = 0;
                        am.f3(new Runnable() { // from class: pcc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                gu guVar2 = guVar;
                                fdc fdcVar2 = fdcVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                hdc hdcVar2 = hdcVar;
                                hdcVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        hdcVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        hdcVar2.L.remove(fdcVar2);
                                        guVar2.run();
                                        break;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        hdcVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        hdcVar2.L.remove(fdcVar2);
                                        guVar2.run();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
            default:
                am.f3(new wo0(obj6, tL_error, (TLObject) obj5, (TLObject) obj4, obj3, (Object) tLObject, obj2, obj, (byte) 11));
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
