// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zeb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ afb b;

    public /* synthetic */ zeb(afb afbVar, byte b) {
        this.a = b;
        this.b = afbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        afb afbVar = this.b;
        switch (b) {
            case 0:
                afbVar.r = false;
                afbVar.invalidate();
                afbVar.a();
                afbVar.c();
                break;
            case 1:
                afbVar.invalidate();
                break;
            default:
                afbVar.setMessageCell(null);
                ArrayList arrayList = afbVar.N;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((vj9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
