// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vga extends esf {
    public final /* synthetic */ wga h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vga(wga wgaVar, o3b o3bVar, long j, int i) {
        super(i, j, o3bVar);
        this.h = wgaVar;
    }

    @Override // esf
    public final void a(ArrayList arrayList) {
        ifa ifaVar;
        n57 messageObject;
        wga wgaVar = this.h;
        yga ygaVar = wgaVar.J;
        int i = 0;
        while (true) {
            ega[] egaVarArr = ygaVar.b0;
            if (i >= egaVarArr.length) {
                ifaVar = null;
                break;
            }
            ifa ifaVar2 = egaVarArr[i].h;
            if (ifaVar2 != null && ifaVar2.getAdapter() == wgaVar) {
                ifaVar = ygaVar.b0[i].h;
                break;
            }
            i++;
        }
        if (ifaVar != null) {
            for (int i2 = 0; i2 < ifaVar.getChildCount(); i2++) {
                View childAt = ifaVar.getChildAt(i2);
                if ((childAt instanceof bha) && (messageObject = ((bha) childAt).getMessageObject()) != null && messageObject.K4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override // esf
    public final boolean d(ArrayList arrayList, ptd ptdVar) {
        i0d i0dVar;
        g3b g3bVar = this.h.s;
        ArrayList<c1d> arrayList2 = ptdVar.views;
        g3bVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                c1d c1dVar = arrayList2.get(i);
                n57 n57Var = (n57) g3bVar.j.get(num);
                if (n57Var != null && (i0dVar = n57Var.l) != null) {
                    i0dVar.views = c1dVar;
                    z = true;
                }
            }
            if (z) {
                g3bVar.x();
            }
        }
        return true;
    }
}
