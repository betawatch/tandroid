// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class y9b {
    public final ArrayList a;
    public float b;
    public float c;
    public float d;
    public float e;

    public y9b(i0d i0dVar) {
        for (int i = 0; i < i0dVar.media_areas.size(); i++) {
            if (i0dVar.media_areas.get(i) instanceof w8c) {
                if (this.a == null) {
                    this.a = new ArrayList();
                }
                this.a.add(new w9b(this, (w8c) i0dVar.media_areas.get(i)));
            } else if (i0dVar.media_areas.get(i) instanceof z8c) {
                if (this.a == null) {
                    this.a = new ArrayList();
                }
                this.a.add(new w9b(this, (z8c) i0dVar.media_areas.get(i)));
            }
        }
    }

    public final void a(ImageReceiver imageReceiver) {
        ArrayList arrayList = this.a;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                w9b w9bVar = (w9b) arrayList.get(i);
                View view = imageReceiver.e;
                switch (w9bVar.a) {
                    case 0:
                        x49 x49Var = (x49) w9bVar.e;
                        if (x49Var.f == view) {
                            break;
                        } else if (x49Var.g) {
                            x49Var.b(false);
                            x49Var.f = view;
                            x49Var.b(true);
                            break;
                        } else {
                            x49Var.f = view;
                            break;
                        }
                    default:
                        w9bVar.e = view;
                        break;
                }
                ((w9b) arrayList.get(i)).a(true);
            }
        }
    }
}
