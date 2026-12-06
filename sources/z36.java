// default package

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class z36 extends be9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final boolean e;
    public final /* synthetic */ e f;

    public /* synthetic */ z36(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        switch (this.c) {
            case 0:
                int i = ef9Var.f;
                if (i == 0 || i == 4 || i == 5 || i == 2) {
                    break;
                }
                break;
            default:
                if (ef9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // ie9
    public final int b() {
        int i;
        byte b = this.c;
        e eVar = this.f;
        boolean z = this.e;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                if (z) {
                    ArrayList arrayList = languageSelectActivity.e;
                    if (arrayList != null) {
                        return arrayList.size();
                    }
                    return 0;
                }
                if (languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().M2()) {
                    int i2 = languageSelectActivity.getMessagesController().N2() ? 3 : 2;
                    if (languageSelectActivity.getMessagesController().M2() && !languageSelectActivity.getMessagesController().N3()) {
                        i2++;
                    }
                    if (languageSelectActivity.f0() || languageSelectActivity.g0()) {
                        i2++;
                    }
                    i = i2 + 1;
                } else {
                    i = 1;
                }
                int size = languageSelectActivity.f.size() + i + 1;
                return !languageSelectActivity.h.isEmpty() ? size + languageSelectActivity.h.size() + 1 : size;
            default:
                gl9 gl9Var = (gl9) eVar;
                if (!z) {
                    return gl9Var.h.size() + (gl9Var.e < 0 ? 0 : 1);
                }
                ArrayList arrayList2 = gl9Var.f;
                if (arrayList2 != null) {
                    return arrayList2.size();
                }
                return 0;
        }
    }

    @Override // ie9
    public final int d(int i) {
        int i2;
        byte b = this.c;
        e eVar = this.f;
        boolean z = this.e;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                if (!z) {
                    if (languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().M2()) {
                        int i3 = i - 1;
                        if (i != 0) {
                            if (languageSelectActivity.getMessagesController().N2()) {
                                int i4 = i - 2;
                                if (i3 == 0) {
                                    languageSelectActivity.manualTranslationPosition = i;
                                    break;
                                } else {
                                    i3 = i4;
                                }
                            } else {
                                languageSelectActivity.manualTranslationPosition = -1;
                            }
                            if (!languageSelectActivity.getMessagesController().M2() || languageSelectActivity.getMessagesController().N3()) {
                                languageSelectActivity.autoTranslationPosition = -1;
                            } else {
                                int i5 = i3 - 1;
                                if (i3 == 0) {
                                    languageSelectActivity.autoTranslationPosition = i;
                                } else {
                                    i3 = i5;
                                }
                            }
                            if (languageSelectActivity.f0() || languageSelectActivity.g0()) {
                                languageSelectActivity.doNotTranslatePosition = i;
                                int i6 = i3 - 1;
                                if (i3 != 0) {
                                    i3 = i6;
                                }
                            }
                            i2 = i3 - 1;
                            if (i3 == 0) {
                                languageSelectActivity.n = i;
                                break;
                            }
                        }
                    } else {
                        i2 = i;
                    }
                    int i7 = i2 - 1;
                    if (i2 != 0) {
                        if (!languageSelectActivity.h.isEmpty()) {
                            if (i7 != languageSelectActivity.h.size()) {
                                if (i7 == languageSelectActivity.f.size() + languageSelectActivity.h.size() + 1) {
                                }
                            }
                        }
                        if (!languageSelectActivity.h.isEmpty() || i7 != languageSelectActivity.f.size()) {
                            languageSelectActivity.r = i - i7;
                        }
                    }
                }
                break;
            default:
                if (z || i != ((gl9) eVar).e) {
                    break;
                }
                break;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x02dd, code lost:
    
        if (r2 == (r0.e.size() - 1)) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0331, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
    
        if (r2 == (r0.f.size() - 1)) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x032f, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0301, code lost:
    
        if (r2 == (r0.h.size() - 1)) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x032d, code lost:
    
        if (r2 == (r0.f.size() - 1)) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0062, code lost:
    
        if (r2 == (r0.h.size() - 1)) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0184, code lost:
    
        if (r4 <= java.lang.Math.min((r8.x - ul.M(34.0f)) / 2.0f, (r8.x - ul.M(84.0f)) - r1.getTextView().getPaint().measureText(r2))) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0189  */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        cg6 cg6Var;
        boolean z;
        int i2;
        int i3;
        String sb;
        boolean z2;
        int i4 = i;
        byte b = this.c;
        boolean z3 = this.e;
        CharSequence charSequence = null;
        r5 = null;
        r5 = null;
        r5 = null;
        lcc lccVar = null;
        charSequence = null;
        e eVar = this.f;
        switch (b) {
            case 0:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) eVar;
                int i5 = ef9Var.f;
                View view = ef9Var.a;
                if (i5 == 0) {
                    if (!z3) {
                        i4 -= languageSelectActivity.r;
                    }
                    ntb ntbVar = (ntb) view;
                    ntbVar.c();
                    if (!z3) {
                        if (!languageSelectActivity.h.isEmpty() && i4 >= 0 && i4 < languageSelectActivity.h.size()) {
                            cg6Var = (cg6) languageSelectActivity.h.get(i4);
                            break;
                        } else {
                            if (!languageSelectActivity.h.isEmpty()) {
                                i4 = gu2.j(1, i4, languageSelectActivity.h);
                            }
                            cg6Var = (i4 < 0 || i4 >= languageSelectActivity.f.size()) ? null : (cg6) languageSelectActivity.f.get(i4);
                            break;
                        }
                    } else {
                        cg6Var = (i4 < 0 || i4 >= languageSelectActivity.e.size()) ? null : (cg6) languageSelectActivity.e.get(i4);
                        break;
                    }
                    if (cg6Var != null) {
                        boolean h = cg6Var.h();
                        String str = cg6Var.a;
                        if (h) {
                            ntbVar.b(String.format("%1$s (%2$s)", str, fg6.M0(2131748798, null)), cg6Var.b, !z);
                        } else {
                            ntbVar.b(str, cg6Var.b, !z);
                        }
                    }
                    ntbVar.setChecked(cg6Var == fg6.D0().B);
                    break;
                } else {
                    if (i5 == 2) {
                        osb osbVar = (osb) view;
                        View view2 = osbVar.e;
                        TextView textView = osbVar.d;
                        TextView textView2 = osbVar.c;
                        boolean z4 = osbVar.I;
                        boolean z5 = fg6.a0;
                        if (z4 != z5) {
                            osbVar.I = z5;
                            textView2.setGravity((z5 ? 5 : 3) | 16);
                            osbVar.removeView(textView2);
                            boolean z6 = fg6.a0;
                            osbVar.addView(textView2, n0f.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 70.0f : osbVar.F, 0.0f, z6 ? osbVar.F : 70.0f, 0.0f));
                            textView.setGravity(fg6.a0 ? 5 : 3);
                            osbVar.removeView(textView);
                            boolean z7 = fg6.a0;
                            osbVar.addView(textView, n0f.d(-2, -2.0f, (z7 ? 5 : 3) | 48, z7 ? 64.0f : osbVar.F, 36.0f, z7 ? osbVar.F : 64.0f, 0.0f));
                            osbVar.removeView(view2);
                            osbVar.addView(view2, n0f.d(37, 20.0f, (fg6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                        }
                        i2 = languageSelectActivity.manualTranslationPosition;
                        if (i4 != i2) {
                            i3 = languageSelectActivity.autoTranslationPosition;
                            if (i4 == i3) {
                                CharSequence M0 = fg6.M0(2131744999, null);
                                boolean f0 = languageSelectActivity.f0();
                                if (!languageSelectActivity.g0() && !languageSelectActivity.f0()) {
                                    r6 = false;
                                }
                                osbVar.f(M0, f0, r6);
                                osbVar.setCheckBoxIcon(languageSelectActivity.getUserConfig().p() ? 0 : R.drawable.permission_locked);
                                break;
                            }
                        } else {
                            osbVar.f(fg6.M0(2131745000, null), languageSelectActivity.g0(), true);
                            osbVar.setCheckBoxIcon(0);
                            break;
                        }
                    } else if (i5 == 3) {
                        ((vj5) view).setText(fg6.M0((i4 == 0 && (languageSelectActivity.getMessagesController().N2() || languageSelectActivity.getMessagesController().M2())) ? 2131743552 : 2131748801, null));
                        break;
                    } else if (i5 == 4) {
                        iub iubVar = (iub) view;
                        iubVar.d();
                        HashSet c0 = gl9.c0();
                        String M02 = fg6.M0(2131751316, null);
                        try {
                            boolean[] zArr = new boolean[1];
                            if (c0.size() != 0) {
                                if (c0.size() != 1) {
                                    Iterator it = c0.iterator();
                                    StringBuilder sb2 = new StringBuilder();
                                    Object[] objArr = true;
                                    while (it.hasNext()) {
                                        String str2 = (String) it.next();
                                        if (objArr == false) {
                                            sb2.append(", ");
                                        }
                                        String A0 = jbc.A0(jbc.F0(str2, zArr, null, false));
                                        if (A0 != null) {
                                            sb2.append(A0);
                                            objArr = false;
                                        }
                                    }
                                    sb = sb2.toString();
                                    try {
                                        float measureText = iubVar.getValueTextView().getPaint().measureText(sb);
                                        Point point = ul.q;
                                        break;
                                    } catch (Exception unused) {
                                        break;
                                    }
                                } else {
                                    charSequence = jbc.A0(jbc.F0((String) c0.iterator().next(), zArr, null, false));
                                }
                            } else {
                                charSequence = "";
                            }
                        } catch (Exception unused2) {
                        }
                        if (charSequence == null) {
                            charSequence = String.format(fg6.J0(c0.size(), "Languages"), Integer.valueOf(c0.size()));
                        }
                        iubVar.c(M02, charSequence, true, false);
                        break;
                    } else if (i5 == 5) {
                        ((iub) view).d();
                        break;
                    } else if (i5 == 6) {
                        atb atbVar = (atb) view;
                        ag1 ag1Var = atbVar.a;
                        boolean z8 = atbVar.n;
                        boolean z9 = fg6.a0;
                        if (z8 != z9) {
                            atbVar.n = z9;
                            ag1Var.setGravity(z9 ? 5 : 3);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ag1Var.getLayoutParams();
                            layoutParams.gravity = (fg6.a0 ? 5 : 3) | 48;
                            ag1Var.setLayoutParams(layoutParams);
                        }
                        if (i4 != languageSelectActivity.n) {
                            atbVar.setTopPadding(0);
                            atbVar.setBottomPadding(16);
                            break;
                        } else {
                            atbVar.setText(fg6.M0(2131743551, null));
                            atbVar.setTopPadding(11);
                            atbVar.setBottomPadding(16);
                            break;
                        }
                    }
                }
                break;
            default:
                gl9 gl9Var = (gl9) eVar;
                int i6 = ef9Var.f;
                View view3 = ef9Var.a;
                if (i6 == 0) {
                    psb psbVar = (psb) view3;
                    if (z3) {
                        if (i4 >= 0 && i4 < gl9Var.f.size()) {
                            lccVar = (lcc) gl9Var.f.get(i4);
                        }
                        break;
                    } else {
                        int i7 = gl9Var.e;
                        if (i7 >= 0 && i4 > i7) {
                            i4--;
                        }
                        if (i4 >= 0 && i4 < gl9Var.h.size()) {
                            lccVar = (lcc) gl9Var.h.get(i4);
                            break;
                        }
                        z2 = false;
                    }
                    if (lccVar != null) {
                        String str3 = lccVar.c;
                        if (str3 == null) {
                            str3 = lccVar.b;
                        }
                        psbVar.b(str3, lccVar.b, false, !z2);
                        psbVar.setChecked(gl9Var.r.contains(lccVar.a));
                        break;
                    }
                } else if (i6 == 1) {
                    break;
                }
                break;
        }
        return;
        charSequence = sb;
        if (charSequence == null) {
        }
        iubVar.c(M02, charSequence, true, false);
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    view = i != 2 ? i != 3 ? (i == 4 || i == 5) ? new iub(context) : i != 6 ? new xja(context, (to9) null) : new atb(context) : new vj5(context) : new osb(context);
                } else {
                    ntb ntbVar = new ntb(context);
                    ntbVar.e = 50;
                    ntbVar.n = (byte) 21;
                    TextView textView = new TextView(context);
                    ntbVar.a = textView;
                    qwb.X(textView, svb.G6, null);
                    er8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    textView.setGravity((fg6.a0 ? 5 : 3) | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = fg6.a0;
                    ntbVar.addView(textView, n0f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 64.0f, 0.0f, z ? 64.0f : 21.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    ntbVar.b = textView2;
                    qwb.X(textView2, svb.z6, null);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setGravity(fg6.a0 ? 5 : 3);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = fg6.a0;
                    ntbVar.addView(textView2, n0f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21.0f : 64.0f, 36.0f, z2 ? 64.0f : 21.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    ntbVar.c = radioButton;
                    radioButton.setSize(ul.M(20.0f));
                    qwb.O(radioButton, svb.g7, svb.h7, null);
                    ntbVar.addView(radioButton, n0f.d(20, 20.0f, (fg6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    ntbVar.h = fg6.a0;
                    ntbVar.setClipChildren(false);
                    view = ntbVar;
                }
                return new md9(view);
            default:
                if (i == 0) {
                    view2 = new psb(context);
                } else if (i != 2) {
                    view2 = new xja(context, (to9) null);
                } else {
                    vj5 vj5Var = new vj5(context);
                    vj5Var.setText(fg6.M0(2131752082, null));
                    view2 = vj5Var;
                }
                return new md9(view2);
        }
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        switch (this.c) {
            case 0:
                View view = ef9Var.a;
                if (view instanceof ntb) {
                    ((ntb) view).c();
                    break;
                }
                break;
        }
    }
}
