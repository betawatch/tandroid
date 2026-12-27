// default package

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z74 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a84 b;

    public /* synthetic */ z74(a84 a84Var, byte b) {
        this.a = b;
        this.b = a84Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        Integer num;
        View view2;
        int U;
        int i;
        TLRPC.StickerSet stickerSet3;
        byte b = this.a;
        a84 a84Var = this.b;
        switch (b) {
            case 0:
                w74 w74Var = a84Var.x;
                if (w74Var != null && (stickerSet = w74Var.b) != null) {
                    i94 i94Var = a84Var.K;
                    if (!i94Var.y2) {
                        i94Var.y2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        arrayList.add(tL_inputStickerSetID);
                        new d74(i94Var, i94Var.c2, i94Var.getContext(), i94Var.d2, arrayList, stickerSet).show();
                        break;
                    }
                }
                break;
            case 1:
                n09 n09Var = a84Var.r;
                TextView textView = a84Var.n;
                TextView textView2 = a84Var.h;
                if (textView2 == null || textView2.getVisibility() != 0 || !textView2.isEnabled()) {
                    if (textView == null || textView.getVisibility() != 0 || !textView.isEnabled()) {
                        if (n09Var != null && n09Var.getVisibility() == 0 && n09Var.y.isEnabled()) {
                            n09Var.performClick();
                            break;
                        }
                    } else {
                        textView.performClick();
                        break;
                    }
                } else {
                    textView2.performClick();
                    break;
                }
                break;
            case 2:
                i94 i94Var2 = a84Var.K;
                ArrayList arrayList2 = i94Var2.t1;
                w74 w74Var2 = a84Var.x;
                if (w74Var2 != null && (stickerSet2 = w74Var2.b) != null) {
                    w74Var2.f = true;
                    t74 t74Var = i94Var2.V;
                    int i2 = i94Var2.g1;
                    ArrayList arrayList3 = i94Var2.u1;
                    v74 v74Var = i94Var2.T;
                    if (!arrayList2.contains(Long.valueOf(stickerSet2.id))) {
                        arrayList2.add(Long.valueOf(a84Var.x.b.id));
                    }
                    a84Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= v74Var.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if (!(v74Var.getChildAt(i3) instanceof y74) || (U = RecyclerView.U((view2 = v74Var.getChildAt(i3)))) < 0 || (i = t74Var.x.get(U)) < 0 || i >= arrayList3.size() || arrayList3.get(i) == null || a84Var.x == null || ((w74) arrayList3.get(i)).b.id != a84Var.x.b.id) {
                            i3++;
                        } else {
                            num = Integer.valueOf(U);
                        }
                    }
                    if (num != null) {
                        t74Var.E(num.intValue(), view2);
                    }
                    if (a84Var.s == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet4 = a84Var.x.b;
                        tL_inputStickerSetID2.id = stickerSet4.id;
                        tL_inputStickerSetID2.access_hash = stickerSet4.access_hash;
                        TLRPC.TL_messages_stickerSet o0 = c57.e0(i2).o0(tL_inputStickerSetID2, true);
                        if (o0 != null && o0.set != null) {
                            e eVar = i94Var2.c2;
                            if (eVar == null) {
                                eVar = new hx0(a84Var, (byte) 5);
                            }
                            h54.A0(eVar, o0, true, null, new f24((Object) a84Var, (byte) 10));
                            break;
                        } else {
                            q28.f(i2).b(a84Var, 67);
                            c57 e0 = c57.e0(i2);
                            a84Var.s = tL_inputStickerSetID2;
                            e0.o0(tL_inputStickerSetID2, false);
                            break;
                        }
                    }
                }
                break;
            case 3:
                i94 i94Var3 = a84Var.K;
                w74 w74Var3 = a84Var.x;
                if (w74Var3 != null && (stickerSet3 = w74Var3.b) != null) {
                    w74Var3.f = false;
                    ArrayList arrayList4 = i94Var3.t1;
                    int i4 = i94Var3.g1;
                    arrayList4.remove(Long.valueOf(stickerSet3.id));
                    a84Var.a(true);
                    o74 o74Var = i94Var3.M;
                    if (o74Var != null) {
                        o74Var.p(i94Var3.getEmojipacks());
                    }
                    i94Var3.U(i94Var3.U.H0());
                    if (a84Var.w == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet5 = a84Var.x.b;
                        tL_inputStickerSetID3.id = stickerSet5.id;
                        tL_inputStickerSetID3.access_hash = stickerSet5.access_hash;
                        TLRPC.TL_messages_stickerSet o02 = c57.e0(i4).o0(tL_inputStickerSetID3, true);
                        if (o02 != null && o02.set != null) {
                            e eVar2 = i94Var3.c2;
                            if (eVar2 == null) {
                                eVar2 = new hx0(a84Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            d34 d34Var = new d34(a84Var, o02, (byte) 4);
                            Pattern pattern = h54.O1;
                            if (eVar3.getFragmentView() != null) {
                                c57.e0(eVar3.getCurrentAccount()).k2(eVar3.getFragmentView().getContext(), o02, null, 0, eVar3, null, true, true, d34Var, false);
                                break;
                            }
                        } else {
                            q28.f(i4).b(a84Var, 67);
                            c57 e02 = c57.e0(i4);
                            a84Var.w = tL_inputStickerSetID3;
                            e02.o0(tL_inputStickerSetID3, false);
                            break;
                        }
                    }
                }
                break;
            case 4:
                j84 j84Var = a84Var.K.x1;
                if (j84Var != null) {
                    j84Var.p();
                    break;
                }
                break;
            case 5:
                j84 j84Var2 = a84Var.K.x1;
                if (j84Var2 != null) {
                    j84Var2.p();
                    break;
                }
                break;
            default:
                j84 j84Var3 = a84Var.K.x1;
                if (j84Var3 != null) {
                    j84Var3.p();
                    break;
                }
                break;
        }
    }
}
