// default package

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ yo0(wq8 wq8Var, yj0 yj0Var, qjf qjfVar, Activity activity, r5c r5cVar, List list, byte b) {
        this.a = b;
        this.e = wq8Var;
        this.c = yj0Var;
        this.f = qjfVar;
        this.d = activity;
        this.g = r5cVar;
        this.b = list;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.d;
        Object obj3 = this.f;
        Object obj4 = this.c;
        Object obj5 = this.b;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                pm.h3(new bp0(bvbVar, (xjf) obj6, tLObject, (List) obj5, (yj0) obj4, (xjf) obj3, (e) obj2, (r5c) obj, (byte) 1));
                break;
            case 1:
                pm.h3(new bp0(bvbVar, (xjf) obj6, tLObject, (List) obj5, (yj0) obj4, (xjf) obj3, (e) obj2, (r5c) obj, (byte) 0));
                break;
            case 2:
                pm.h3(new bp0(obj6, bvbVar, tLObject, obj5, obj4, obj3, obj2, obj, (byte) 7));
                break;
            case 3:
                rd7 rd7Var = (rd7) obj6;
                Activity activity = (Activity) obj5;
                bf bfVar = (bf) obj4;
                yf7 yf7Var = (yf7) obj3;
                e eVar = (e) obj2;
                e2e e2eVar = (e2e) obj;
                rd7Var.getClass();
                if (bvbVar != null) {
                    pm.h3(new lb7((Object) rd7Var, (Object) yf7Var, (Object) activity, (Object) bfVar, (Object) bvbVar, (Object) eVar, (Object) e2eVar, (byte) 1));
                    break;
                } else {
                    if (activity != null) {
                        pm.h3(new fc7(activity, bfVar, (byte) 0));
                    }
                    rd7Var.d4((k8d) tLObject, false);
                    pm.h3(new vg(yf7Var, (byte) 2));
                    break;
                }
            case 4:
                m7g m7gVar = (m7g) obj6;
                m7gVar.getClass();
                pm.h3(new bp0((Object) m7gVar, bvbVar, (TLObject) obj5, (Object) tLObject, obj4, obj3, obj2, obj, (byte) 9));
                break;
            case 5:
                pm.h3(new bp0(tLObject, (wq8) obj6, (yj0) obj4, (qjf) obj3, (Activity) obj2, (r5c) obj, (List) obj5, bvbVar, (byte) 11));
                break;
            case 6:
                pm.h3(new bp0(tLObject, (wq8) obj6, (yj0) obj4, (qjf) obj3, (Activity) obj2, (r5c) obj, (List) obj5, bvbVar, (byte) 10));
                break;
            case 7:
                final fcf fcfVar = (fcf) obj6;
                final i0d i0dVar = (i0d) obj5;
                final String str = (String) obj4;
                final kci kciVar = (kci) obj3;
                final uu uuVar = (uu) obj2;
                h1d h1dVar = (h1d) obj;
                fcfVar.getClass();
                if (!(tLObject instanceof vpd)) {
                    final byte b2 = 1;
                    pm.h3(new Runnable() { // from class: ibf
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            uu uuVar2 = uuVar;
                            kci kciVar2 = kciVar;
                            String str2 = str;
                            i0d i0dVar2 = i0dVar;
                            fcf fcfVar2 = fcfVar;
                            fcfVar2.getClass();
                            switch (b3) {
                                case 0:
                                    i0dVar2.translatedLng = str2;
                                    i0dVar2.translatedText = null;
                                    fcfVar2.getMessagesController().S1().k.h(i0dVar2.dialogId, i0dVar2);
                                    fcfVar2.T.remove(kciVar2);
                                    uuVar2.run();
                                    break;
                                default:
                                    i0dVar2.translatedLng = str2;
                                    i0dVar2.translatedText = null;
                                    fcfVar2.getMessagesController().S1().k.h(i0dVar2.dialogId, i0dVar2);
                                    fcfVar2.T.remove(kciVar2);
                                    uuVar2.run();
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<h1d> arrayList = ((vpd) tLObject).result;
                    if (arrayList.size() > 0) {
                        pm.h3(new lb7((Object) fcfVar, (Object) i0dVar, (Object) str, (Object) h1dVar, (Object) arrayList.get(0), (Object) kciVar, (Object) uuVar, (byte) 21));
                        break;
                    } else {
                        final byte b3 = 0;
                        pm.h3(new Runnable() { // from class: ibf
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                uu uuVar2 = uuVar;
                                kci kciVar2 = kciVar;
                                String str2 = str;
                                i0d i0dVar2 = i0dVar;
                                fcf fcfVar2 = fcfVar;
                                fcfVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        i0dVar2.translatedLng = str2;
                                        i0dVar2.translatedText = null;
                                        fcfVar2.getMessagesController().S1().k.h(i0dVar2.dialogId, i0dVar2);
                                        fcfVar2.T.remove(kciVar2);
                                        uuVar2.run();
                                        break;
                                    default:
                                        i0dVar2.translatedLng = str2;
                                        i0dVar2.translatedText = null;
                                        fcfVar2.getMessagesController().S1().k.h(i0dVar2.dialogId, i0dVar2);
                                        fcfVar2.T.remove(kciVar2);
                                        uuVar2.run();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
            default:
                pm.h3(new bp0((UserInfoActivity) obj6, bvbVar, (TLMethod) obj5, (wfb) obj4, (x8d) obj3, tLObject, (int[]) obj2, (ArrayList) obj));
                break;
        }
    }

    public /* synthetic */ yo0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
